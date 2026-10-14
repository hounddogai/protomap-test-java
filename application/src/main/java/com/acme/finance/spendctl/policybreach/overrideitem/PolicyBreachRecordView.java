package com.acme.finance.spendctl.policybreach.overrideitem;

/** How screens and exports show a policy breach record. */
public record PolicyBreachRecordView(
        String code,
        String label,
        String archivedText,
        String ceiling,
        String active,
        String ownerIdText,
        String statusLabel) {}
