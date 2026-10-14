package com.acme.finance.regreport.statutoryreturn.estimate;

/** How screens and exports show a default statutory return slot. */
public record DefaultStatutoryReturnSlotView(
        String codeText,
        String labelText,
        String ceiling,
        String attempts,
        String updatedAt,
        String approvalLimit,
        String threshold,
        String discountText,
        String interestRate,
        String statusLabel) {}
