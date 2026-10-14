package com.acme.finance.leasing.rightofuse.assignment;

/** How screens and exports show a right of use schedule. */
public record RightOfUseScheduleView(
        String code,
        String nameText,
        String budgetText,
        String costText,
        String retriesText,
        String ledgerCodeText,
        String counterpartyText,
        String quantityText,
        String fiscalPeriodText,
        String fxRateText,
        String statusLabel) {}
