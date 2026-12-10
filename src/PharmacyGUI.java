
import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class PharmacyGUI extends JFrame {

    // Colors
    Color dark = new Color(23, 40, 61);
    Color green = new Color(35, 180, 145);
    Color background = new Color(243, 246, 249);

    // Pharmacy
    Pharmacy pharmacy = new Pharmacy();

    // Table Model
    String[] columns = {
        "SKU", "Medicine Name", "Price", "Quantity", "Expiry Date"
    };

    DefaultTableModel model = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    // Dashboard Labels
    JLabel totalMedicinesLabel = new JLabel("0");
    JLabel lowStockLabel = new JLabel("0");
    JLabel totalStockLabel = new JLabel("0");
    JLabel willExpairLabel = new JLabel("0");
    public PharmacyGUI() {

        setTitle("Pharma Care");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Sample Medicines
        pharmacy.addMedicine(new Medicine(1001, "Paracetamol", 10.0, 50, "2025-12-31"));
        pharmacy.addMedicine(new Medicine(1002, "Amoxicillin", 15.5, 40, "2026-03-31"));
        pharmacy.addMedicine(new Medicine(1003, "Cetirizine", 8.0, 35, "2026-01-31"));
        pharmacy.addMedicine(new Medicine(1004, "Ibuprofen", 12.0, 45, "2025-11-30"));
        pharmacy.addMedicine(new Medicine(1005, "Omeprazole", 18.0, 30, "2026-12-11"));
        pharmacy.addMedicine(new Medicine(1006, "Aspirin", 9.5, 25, "2026-02-28"));
        pharmacy.addMedicine(new Medicine(1007, "Metformin", 20.0, 20, "2026-09-30"));
        pharmacy.addMedicine(new Medicine(1008, "Azithromycin", 25.0, 15, "2025-10-31"));
        pharmacy.addMedicine(new Medicine(1009, "Vitamin C", 7.0, 60, "2027-01-31"));
        pharmacy.addMedicine(new Medicine(1010, "Cough Syrup", 14.5, 22, "2026-04-30"));

        // Main Content
        CardLayout cardLayout = new CardLayout();
        JPanel content = new JPanel(cardLayout);
        content.setBackground(background);

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setBackground(dark);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setLayout(new GridLayout(5, 1, 0, 10));

        sidebar.setBorder(
            BorderFactory.createEmptyBorder(25, 15, 25, 15)
        );

        JLabel logo = new JLabel("PHARMA CARE");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 21));
        sidebar.add(logo);

        String[] menuItems = {
            "Dashboard",
            "Medicines",
            "Sales"
        };

        // Dashboard Page
        JPanel dashboardPage = new JPanel(new BorderLayout());
        dashboardPage.setBackground(background);

        // Dashboard Title
        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(dark);
        title.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 20, 30)
        );

        dashboardPage.add(title, BorderLayout.NORTH);

        // Cards Panel
        JPanel cardsPanel = new JPanel(
            new GridLayout(0, 2, 20, 20)
        );

        cardsPanel.setBackground(background);
        cardsPanel.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Dashboard Cards

        cardsPanel.add(
            createCard("Expires Soon", willExpairLabel, Color.RED)
        );

        cardsPanel.add(
            createCard("Total Medicines", totalMedicinesLabel, green)
        );

        cardsPanel.add(
            createCard(
                "Low Stock",
                lowStockLabel,
                new Color(230, 160, 50)
            )
        );

        cardsPanel.add(
            createCard(
                "Total Stock",
                totalStockLabel,
                new Color(65, 130, 220)
            )
        );

        // Dashboard Scroll
        JScrollPane dashboardScroll = new JScrollPane(cardsPanel);

        dashboardScroll.setBorder(null);

        dashboardScroll.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        dashboardScroll.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        dashboardScroll.getVerticalScrollBar().setUnitIncrement(15);

        dashboardPage.add(dashboardScroll, BorderLayout.CENTER);

        // Medicines Page
        JPanel medicinesPage = new JPanel(new BorderLayout());
        medicinesPage.setBackground(background);

        JLabel medicinesTitle = new JLabel("Medicine Inventory");
        medicinesTitle.setFont(new Font("Arial", Font.BOLD, 28));
        medicinesTitle.setForeground(dark);
        medicinesTitle.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 20, 30)
        );

       JButton addMedicineButton = new JButton("+ Add Medicine");
       addMedicineButton.setBackground(green);
       addMedicineButton.setForeground(Color.WHITE);
       addMedicineButton.setFont(new Font("Arial", Font.BOLD, 14));
       addMedicineButton.setFocusPainted(false);

       JButton sellButton = new JButton("Sell");
       sellButton.setBackground(new Color(65, 130, 220));
       sellButton.setForeground(Color.WHITE);
       sellButton.setFont(new Font("Arial", Font.BOLD, 14));
       sellButton.setFocusPainted(false);

       JPanel headerButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
       headerButtons.setBackground(background);
       headerButtons.add(sellButton);
       headerButtons.add(addMedicineButton);

       JPanel inventoryHeader = new JPanel(new BorderLayout());
       inventoryHeader.setBackground(background);
       inventoryHeader.setBorder(BorderFactory.createEmptyBorder(25, 30, 15, 30));
       inventoryHeader.add(medicinesTitle, BorderLayout.WEST);
       inventoryHeader.add(headerButtons, BorderLayout.EAST);

        // Add Existing Medicines to Table
        for (Medicine medicine : pharmacy.getAllMedicines()) {

            model.addRow(new Object[] {
                medicine.getSKU(),
                medicine.getName(),
                medicine.getPrice(),
                medicine.getQuantity(),
                medicine.getExpiryDate()
            });
        }

        JTable table = new JTable(model);

        // Sorting and searching
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JTextField searchField = new JTextField(18);
        JButton searchButton = new JButton("Search");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");

        searchButton.setBackground(dark);
        editButton.setBackground(new Color(65, 130, 220));
        deleteButton.setBackground(new Color(210, 70, 70));
        searchButton.setForeground(Color.WHITE);
        editButton.setForeground(Color.WHITE);
        deleteButton.setForeground(Color.WHITE);

        JPanel actionBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        actionBar.setBackground(background);
        actionBar.add(new JLabel("Search:"));
        actionBar.add(searchField);
        actionBar.add(searchButton);
        actionBar.add(editButton);
        actionBar.add(deleteButton);

        JPanel inventoryTop = new JPanel(new BorderLayout());
        inventoryTop.setBackground(background);
        inventoryTop.add(inventoryHeader, BorderLayout.NORTH);
        inventoryTop.add(actionBar, BorderLayout.SOUTH);
        medicinesPage.add(inventoryTop, BorderLayout.NORTH);
        
        table.setRowHeight(35);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        table.getTableHeader().setBackground(dark);
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
            BorderFactory.createEmptyBorder(10, 30, 30, 30)
        );

        medicinesPage.add(scrollPane, BorderLayout.CENTER);

        // Search button and live search
        searchButton.addActionListener(e -> {
            applySearch(searchField.getText(), sorter);
        });

        searchField.addActionListener(e -> {
            applySearch(searchField.getText(), sorter);
        });

        searchField.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {
                @Override
                public void insertUpdate(javax.swing.event.DocumentEvent e) {
                    applySearch(searchField.getText(), sorter);
                }
                @Override
                public void removeUpdate(javax.swing.event.DocumentEvent e) {
                    applySearch(searchField.getText(), sorter);
                }
                @Override
                public void changedUpdate(javax.swing.event.DocumentEvent e) {
                    applySearch(searchField.getText(), sorter);
                }
            }
        );

        // Delete selected medicine
        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a medicine first!");
                return;
            }

            int modelRow = table.convertRowIndexToModel(selectedRow);
            int SKU = (Integer) model.getValueAt(modelRow, 0);

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this medicine?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                pharmacy.deleteMedicine(SKU);
                model.removeRow(modelRow);
                updateDashboard();
                JOptionPane.showMessageDialog(this, "Medicine deleted successfully!");
            }
        });

        // Edit selected medicine
        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a medicine first!");
                return;
            }

            int modelRow = table.convertRowIndexToModel(selectedRow);
            int SKU = (Integer) model.getValueAt(modelRow, 0);

            JTextField editNameField = new JTextField(model.getValueAt(modelRow, 1).toString());
            JTextField editPriceField = new JTextField(model.getValueAt(modelRow, 2).toString());
            JTextField editQuantityField = new JTextField(model.getValueAt(modelRow, 3).toString());
            JTextField editExpiryField = new JTextField(model.getValueAt(modelRow, 4).toString());

            JPanel editForm = new JPanel(new GridLayout(4, 2, 10, 10));
            editForm.add(new JLabel("Medicine Name:"));
            editForm.add(editNameField);
            editForm.add(new JLabel("Price:"));
            editForm.add(editPriceField);
            editForm.add(new JLabel("Quantity:"));
            editForm.add(editQuantityField);
            editForm.add(new JLabel("Expiry Date:"));
            editForm.add(editExpiryField);

            int result = JOptionPane.showConfirmDialog(
                this,
                editForm,
                "Edit Medicine",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );

            if (result == JOptionPane.OK_OPTION) {
                try {
                    String name = editNameField.getText().trim();
                    double price = Double.parseDouble(editPriceField.getText().trim());
                    int quantity = Integer.parseInt(editQuantityField.getText().trim());
                    String expiry = editExpiryField.getText().trim();

                    if (name.isEmpty() || expiry.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Please fill all fields!");
                        return;
                    }

                    if (price <= 0 || quantity < 0) {
                        JOptionPane.showMessageDialog(
                            this,
                            "Price must be positive and quantity cannot be negative."
                        );
                        return;
                    }

                    pharmacy.updateMedicine(SKU, expiry, price, quantity, name);

                    model.setValueAt(name, modelRow, 1);
                    model.setValueAt(price, modelRow, 2);
                    model.setValueAt(quantity, modelRow, 3);
                    model.setValueAt(expiry, modelRow, 4);

                    updateDashboard();
                    JOptionPane.showMessageDialog(this, "Medicine updated successfully!");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid numbers for Price and Quantity."
                    );
                }
            }
        });

        // Sales Page
        JPanel salesPage = new JPanel(new BorderLayout());
        salesPage.setBackground(background);

        JLabel salesTitle = new JLabel("Sales");
        salesTitle.setFont(new Font("Arial", Font.BOLD, 28));
        salesTitle.setForeground(dark);
        salesTitle.setBorder(BorderFactory.createEmptyBorder(25, 30, 15, 30));

        // Searchable medicine list
        DefaultTableModel salesMedicineModel = new DefaultTableModel(
            new String[] {"SKU", "Medicine Name", "Price", "Available Quantity"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable salesMedicineTable = new JTable(salesMedicineModel);
        salesMedicineTable.setRowHeight(30);
        TableRowSorter<DefaultTableModel> salesSorter =
            new TableRowSorter<>(salesMedicineModel);
        salesMedicineTable.setRowSorter(salesSorter);

        JTextField salesSearchField = new JTextField(18);
        JButton salesSearchButton = new JButton("Search");
        JButton addToInvoiceButton = new JButton("Add to Invoice");
        JTextField saleQuantityField = new JTextField("1", 5);

        salesSearchButton.setBackground(dark);
        addToInvoiceButton.setBackground(green);
        salesSearchButton.setForeground(Color.WHITE);
        addToInvoiceButton.setForeground(Color.WHITE);

        JPanel salesSearchBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        salesSearchBar.setBackground(background);
        salesSearchBar.add(new JLabel("Search Medicine:"));
        salesSearchBar.add(salesSearchField);
        salesSearchBar.add(salesSearchButton);
        salesSearchBar.add(new JLabel("Quantity:"));
        salesSearchBar.add(saleQuantityField);
        salesSearchBar.add(addToInvoiceButton);

        JPanel salesTop = new JPanel(new BorderLayout());
        salesTop.setBackground(background);
        salesTop.add(salesTitle, BorderLayout.NORTH);
        salesTop.add(salesSearchBar, BorderLayout.SOUTH);
        salesPage.add(salesTop, BorderLayout.NORTH);

        // Invoice table
        DefaultTableModel invoiceModel = new DefaultTableModel(
            new String[] {"SKU", "Medicine Name", "Unit Price", "Quantity", "Total"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable invoiceTable = new JTable(invoiceModel);
        invoiceTable.setRowHeight(30);

        JLabel invoiceTotalLabel = new JLabel("Invoice Total: 0.00 EGP");
        invoiceTotalLabel.setFont(new Font("Arial", Font.BOLD, 20));
        invoiceTotalLabel.setForeground(dark);

        JButton removeInvoiceItemButton = new JButton("Remove Item");
        JButton completeSaleButton = new JButton("Complete Sale");
        removeInvoiceItemButton.setBackground(new Color(210, 70, 70));
        completeSaleButton.setBackground(green);
        removeInvoiceItemButton.setForeground(Color.WHITE);
        completeSaleButton.setForeground(Color.WHITE);

        JPanel invoiceBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 12));
        invoiceBottom.setBackground(background);
        invoiceBottom.add(removeInvoiceItemButton);
        invoiceBottom.add(invoiceTotalLabel);
        invoiceBottom.add(completeSaleButton);

        JPanel invoicePanel = new JPanel(new BorderLayout(0, 8));
        invoicePanel.setBackground(background);
        invoicePanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 25, 30));
        JLabel invoiceTitle = new JLabel("Current Invoice");
        invoiceTitle.setFont(new Font("Arial", Font.BOLD, 20));
        invoiceTitle.setForeground(dark);
        invoicePanel.add(invoiceTitle, BorderLayout.NORTH);
        invoicePanel.add(new JScrollPane(invoiceTable), BorderLayout.CENTER);
        invoicePanel.add(invoiceBottom, BorderLayout.SOUTH);

        JPanel salesCenter = new JPanel(new GridLayout(2, 1, 0, 10));
        salesCenter.setBackground(background);
        salesCenter.add(new JScrollPane(salesMedicineTable));
        salesCenter.add(invoicePanel);
        salesPage.add(salesCenter, BorderLayout.CENTER);

        // Fill medicine search table from the current inventory
        Runnable refreshSalesMedicineTable = () -> {
            salesMedicineModel.setRowCount(0);
            for (Medicine medicine : pharmacy.getAllMedicines()) {
                salesMedicineModel.addRow(new Object[] {
                    medicine.getSKU(),
                    medicine.getName(),
                    medicine.getPrice(),
                    medicine.getQuantity()
                });
            }
            salesSorter.setRowFilter(null);
            salesSearchField.setText("");
        };

        Runnable updateInvoiceTotal = () -> {
            double total = 0;
            for (int row = 0; row < invoiceModel.getRowCount(); row++) {
                total += (double) invoiceModel.getValueAt(row, 4);
            }
            invoiceTotalLabel.setText(String.format("Invoice Total: %.2f EGP", total));
        };

        salesSearchButton.addActionListener(e ->
            applySearch(salesSearchField.getText(), salesSorter)
        );
        salesSearchField.addActionListener(e ->
            applySearch(salesSearchField.getText(), salesSorter)
        );
        salesSearchField.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {
                @Override
                public void insertUpdate(javax.swing.event.DocumentEvent e) {
                    applySearch(salesSearchField.getText(), salesSorter);
                }
                @Override
                public void removeUpdate(javax.swing.event.DocumentEvent e) {
                    applySearch(salesSearchField.getText(), salesSorter);
                }
                @Override
                public void changedUpdate(javax.swing.event.DocumentEvent e) {
                    applySearch(salesSearchField.getText(), salesSorter);
                }
            }
        );

        // Add selected medicine to invoice
        addToInvoiceButton.addActionListener(e -> {
            int selectedRow = salesMedicineTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a medicine first!");
                return;
            }

            try {
                int quantityToAdd = Integer.parseInt(saleQuantityField.getText().trim());
                if (quantityToAdd <= 0) {
                    JOptionPane.showMessageDialog(this, "Quantity must be greater than zero.");
                    return;
                }

                int salesModelRow = salesMedicineTable.convertRowIndexToModel(selectedRow);
                int sku = (Integer) salesMedicineModel.getValueAt(salesModelRow, 0);
                Medicine medicine = pharmacy.searchMedicine(sku);

                if (medicine == null || quantityToAdd > medicine.getQuantity()) {
                    JOptionPane.showMessageDialog(this, "Not enough stock available.");
                    return;
                }

                int invoiceRow = -1;
                for (int row = 0; row < invoiceModel.getRowCount(); row++) {
                    if ((Integer) invoiceModel.getValueAt(row, 0) == sku) {
                        invoiceRow = row;
                        break;
                    }
                }

                int newQuantity = quantityToAdd;
                if (invoiceRow != -1) {
                    newQuantity += (Integer) invoiceModel.getValueAt(invoiceRow, 3);
                }

                if (newQuantity > medicine.getQuantity()) {
                    JOptionPane.showMessageDialog(this, "Invoice quantity is greater than available stock.");
                    return;
                }

                double lineTotal = medicine.getPrice() * newQuantity;
                if (invoiceRow == -1) {
                    invoiceModel.addRow(new Object[] {
                        sku, medicine.getName(), medicine.getPrice(), newQuantity, lineTotal
                    });
                } else {
                    invoiceModel.setValueAt(newQuantity, invoiceRow, 3);
                    invoiceModel.setValueAt(lineTotal, invoiceRow, 4);
                }

                updateInvoiceTotal.run();
                saleQuantityField.setText("1");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid quantity.");
            }
        });

        // Remove selected invoice item
        removeInvoiceItemButton.addActionListener(e -> {
            int selectedRow = invoiceTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select an invoice item first.");
                return;
            }
            invoiceModel.removeRow(selectedRow);
            updateInvoiceTotal.run();
        });

        // Complete sale and update stock
        completeSaleButton.addActionListener(e -> {
            if (invoiceModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "The invoice is empty.");
                return;
            }

            // Validate all quantities before changing any stock.
            for (int row = 0; row < invoiceModel.getRowCount(); row++) {
                int sku = (Integer) invoiceModel.getValueAt(row, 0);
                int quantity = (Integer) invoiceModel.getValueAt(row, 3);
                Medicine medicine = pharmacy.searchMedicine(sku);

                if (medicine == null || quantity <= 0 || medicine.getQuantity() < quantity) {
                    JOptionPane.showMessageDialog(
                        this, "Stock changed or is not enough. Please review the invoice."
                    );
                    refreshSalesMedicineTable.run();
                    return;
                }
            }

            double saleTotal = 0;
            for (int row = 0; row < invoiceModel.getRowCount(); row++) {
                int sku = (Integer) invoiceModel.getValueAt(row, 0);
                int quantity = (Integer) invoiceModel.getValueAt(row, 3);
                saleTotal += pharmacy.sellMedicine(sku, quantity);
            }

            // Update the main Medicines table quantities.
            for (int row = 0; row < model.getRowCount(); row++) {
                int sku = (Integer) model.getValueAt(row, 0);
                Medicine medicine = pharmacy.searchMedicine(sku);
                if (medicine != null) {
                    model.setValueAt(medicine.getQuantity(), row, 3);
                }
            }

            updateDashboard();
            invoiceModel.setRowCount(0);
            updateInvoiceTotal.run();
            refreshSalesMedicineTable.run();

            JOptionPane.showMessageDialog(
                this,
                String.format("Sale completed successfully!\\nTotal: %.2f EGP", saleTotal)
            );
            cardLayout.show(content, "Medicines");
        });

        refreshSalesMedicineTable.run();

        sellButton.addActionListener(e -> {
            refreshSalesMedicineTable.run();
            cardLayout.show(content, "Sales");
        });

        // Add Medicine Page
     JDialog addDialog = new JDialog(this, "Add Medicine", true);
     addDialog.setSize(500, 450);
     addDialog.setLocationRelativeTo(this);
     addDialog.setLayout(new BorderLayout());
     addDialog.getContentPane().setBackground(background);
        // Form Fields
        JPanel form = new JPanel(new GridLayout(5, 2, 15, 20));
        form.setBackground(Color.WHITE);

        form.setBorder(
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );

        JTextField SKUField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField quantityField = new JTextField();
        JTextField expiryDateField = new JTextField();

        form.add(new JLabel("Medicine SKU:"));
        form.add(SKUField);

        form.add(new JLabel("Medicine Name:"));
        form.add(nameField);

        form.add(new JLabel("Price:"));
        form.add(priceField);

        form.add(new JLabel("Quantity:"));
        form.add(quantityField);

        form.add(new JLabel("Expiry Date:"));
        form.add(expiryDateField);

        // Save Button
        JButton saveButton = new JButton("Save Medicine");

        saveButton.setBackground(green);
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Arial", Font.BOLD, 16));
        saveButton.setFocusPainted(false);

        JPanel formContainer = new JPanel(new BorderLayout(0, 20));
        formContainer.setBackground(background);

        formContainer.setBorder(
            BorderFactory.createEmptyBorder(20, 30, 30, 30)
        );

        formContainer.add(form, BorderLayout.CENTER);
        formContainer.add(saveButton, BorderLayout.SOUTH);

        addDialog.add(formContainer, BorderLayout.CENTER);

        addMedicineButton.addActionListener(e -> {
            addDialog.setVisible(true);
        });

        // Save Medicine Action
        saveButton.addActionListener(e -> {

            try {

                int SKU = Integer.parseInt(SKUField.getText().trim());
                String name = nameField.getText().trim();

                double price = Double.parseDouble(
                    priceField.getText().trim()
                );

                int quantity = Integer.parseInt(
                    quantityField.getText().trim()
                );

                String expiryDate = expiryDateField.getText().trim();

                // Check Empty Fields
                if (name.isEmpty() || expiryDate.isEmpty()) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields!"
                    );

                    return;
                }

                // Validate Values
                if (SKU <= 0 || price <= 0 || quantity < 0) {

                    JOptionPane.showMessageDialog(
                        this,
                        "SKU and Price must be positive. Quantity cannot be negative."
                    );

                    return;
                }

                // Check Duplicate SKU
                if (pharmacy.searchMedicine(SKU) != null) {

                    JOptionPane.showMessageDialog(
                        this,
                        "This Medicine SKU already exists!"
                    );

                    return;
                }

                // Create and Add Medicine
                Medicine newMedicine = new Medicine(
                    SKU, name, price, quantity, expiryDate
                );

                pharmacy.addMedicine(newMedicine);

                // Update Table
                model.addRow(new Object[] {
                    SKU, name, price, quantity, expiryDate
                });

                // Update Dashboard
                updateDashboard();

                // Clear Fields
                SKUField.setText("");
                nameField.setText("");
                priceField.setText("");
                quantityField.setText("");
                expiryDateField.setText("");

                JOptionPane.showMessageDialog(
                    this,
                    "Medicine added successfully!"
                );

                // Open Medicines Page
              addDialog.dispose();
            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers for SKU, Price and Quantity."
                );
            }
        });

        // Add Pages to CardLayout
        content.add(dashboardPage, "Dashboard");
        content.add(medicinesPage, "Medicines");
        content.add(salesPage, "Sales");

        // Sidebar Buttons
        for (String item : menuItems) {

            JButton button = new JButton(item);

            button.setFont(new Font("Arial", Font.BOLD, 15));
            button.setForeground(Color.WHITE);
            button.setBackground(dark);
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setHorizontalAlignment(SwingConstants.LEFT);

            button.addActionListener(e -> {

                if (item.equals("Dashboard") ||
                    item.equals("Medicines") ||
                    item.equals("Sales")) {

                    if (item.equals("Sales")) {
                        refreshSalesMedicineTable.run();
                    }
                    cardLayout.show(content, item);
                }
            });

            sidebar.add(button);
        }

        // Add Components to Window
        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);

        // Update Dashboard Numbers
        updateDashboard();

        // Show Dashboard First
        cardLayout.show(content, "Dashboard");
    }

    // Apply text filter to the medicines table
    private void applySearch(
        String text,
        TableRowSorter<DefaultTableModel> sorter
    ) {
        String searchText = text.trim();

        if (searchText.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(searchText)
                )
            );
        }
    }

    // Create Statistics Card
    private JPanel createCard(
        String title,
        JLabel valueLabel,
        Color accent
    ) {

        JPanel card = new JPanel(new BorderLayout());

        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(225, 230, 235)
                ),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            )
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        titleLabel.setForeground(Color.GRAY);

        valueLabel.setFont(new Font("Arial", Font.BOLD, 36));
        valueLabel.setForeground(accent);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    // Update Dashboard Statistics
    private void updateDashboard() {
       int expiringSoon = 0;

LocalDate today = LocalDate.now();
LocalDate nextMonth = today.plusDays(30);

for (Medicine medicine : pharmacy.getAllMedicines()) {

    LocalDate expiry = LocalDate.parse(medicine.getExpiryDate());

    if (!expiry.isBefore(today) && !expiry.isAfter(nextMonth)) {
        expiringSoon++;
    }
}

willExpairLabel.setText(String.valueOf(expiringSoon));
        int totalMedicines = pharmacy.getAllMedicines().size();
        int lowStock = 0;
        int totalStock = 0;

        for (Medicine medicine : pharmacy.getAllMedicines()) {

            totalStock += medicine.getQuantity();

            if (medicine.getQuantity() <= 10) {
                lowStock++;
            }
        }

        totalMedicinesLabel.setText(
            String.valueOf(totalMedicines)
        );

        lowStockLabel.setText(
            String.valueOf(lowStock)
        );

        totalStockLabel.setText(
            String.valueOf(totalStock)
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new PharmacyGUI().setVisible(true);
        });
    }
}
