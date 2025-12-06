/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package roderick.labact;

import javax.swing.*;
import java.awt.event.*;
import java.util.HashSet;
/**
 *
 * @author PUP-CITE-L1PC24
 */

public class LABB extends JFrame {

    private final JTextField itemField;
    private final DefaultListModel<String> listModel;
    private final JList<String> itemList;
    private final HashSet<String> grocerySet;

    public LABB() {
        setTitle("Grocery List");
        setLayout(null);

        grocerySet = new HashSet<String>();
        listModel = new DefaultListModel<String>();
        itemList = new JList<String>(listModel);


        JLabel enterLabel = new JLabel("Enter Grocery Item");
        enterLabel.setBounds(180, 20, 150, 25);
        add(enterLabel);

        itemField = new JTextField();
        itemField.setBounds(20, 20, 150, 30);
        add(itemField);

        JButton addButton = new JButton("Add Item");
        addButton.setBounds(20, 70, 150, 30);
        add(addButton);

        JButton removeButton = new JButton("Remove Item");
        removeButton.setBounds(20, 120, 150, 30);
        add(removeButton);

        JButton markButton = new JButton("Mark as Bought");
        markButton.setBounds(20, 170, 150, 30);
        add(markButton);

        JButton viewButton = new JButton("View List");
        viewButton.setBounds(20, 220, 150, 30);
        add(viewButton);

        JScrollPane scrollPane = new JScrollPane(itemList);
        scrollPane.setBounds(180, 50, 180, 200);
        add(scrollPane);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addItem();
            }
        });

        removeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeItem();
            }
        });

        markButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                markItem();
            }
        });

        viewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                viewItems();
            }
        });

        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void addItem() {
        String item = itemField.getText().trim();

        if (item.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an item!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (grocerySet.contains(item.toLowerCase())) {
            JOptionPane.showMessageDialog(this, "Item already exists!", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        grocerySet.add(item.toLowerCase());
        listModel.addElement(item);
        itemField.setText("");
    }

    private void removeItem() {
        String selected = itemList.getSelectedValue();

        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select an item to remove!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        grocerySet.remove(selected.toLowerCase().replace(" (bought)", ""));
        listModel.removeElement(selected);
    }

    private void markItem() {
        String selected = itemList.getSelectedValue();

        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select an item to mark as bought!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (selected.endsWith(" (bought)")) {
            JOptionPane.showMessageDialog(this, "Item is already marked as bought!");
            return;
        }

        int index = itemList.getSelectedIndex();
        String updatedItem = selected + " (bought)";

        listModel.set(index, updatedItem);

        grocerySet.remove(selected.toLowerCase());
        grocerySet.add(updatedItem.toLowerCase());

        JOptionPane.showMessageDialog(this, selected + " Marked as bought!");
    }

    private void viewItems() {
        if (listModel.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your grocery list is empty.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < listModel.size(); i++) {
            sb.append(listModel.get(i)).append("\n");
        }

        JOptionPane.showMessageDialog(this, "Items:\n" + sb.toString());
    }

    public static void main(String[] args) {
        LABB LABB = new LABB();
    }
}