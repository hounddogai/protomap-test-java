package com.acme.finance.leasing.lease.checkpoint;

/** How screens and exports show a pending lease policy. */
public record PendingLeasePolicyView(
        String codeText,
        String nameText,
        String batchSizeText,
        String invoiceRefText,
        String reviewer,
        String description,
        String category,
        String principal,
        String entityCode,
        String taxRate,
        String statusLabel) {}
