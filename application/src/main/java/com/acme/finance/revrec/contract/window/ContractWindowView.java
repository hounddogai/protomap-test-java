package com.acme.finance.revrec.contract.window;

/** How screens and exports show a contract window. */
public record ContractWindowView(
        String code,
        String label,
        String title,
        String ownerId,
        String priorityText,
        String approvalLimit,
        String sourceText,
        String sequenceText,
        String statusLabel) {}
