package com.acme.finance.credit.covenant.mapping;

/** How screens and exports show a covenant request. */
public record CovenantRequestView(
        String codeText,
        String label,
        String approvedText,
        String revision,
        String channelText,
        String title,
        String description,
        String name,
        String statusLabel) {}
