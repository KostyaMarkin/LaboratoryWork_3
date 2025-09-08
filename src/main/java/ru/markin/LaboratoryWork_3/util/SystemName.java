package ru.markin.LaboratoryWork_3.util;

public enum SystemName {
    ERP("Enterprise Resource Planning"),
    CRM("Customer Relationship Management"),
    WMS("Warehouse Management System");

    private final String name;

    private SystemName(String name) {
        this.name = name;
    }
}
