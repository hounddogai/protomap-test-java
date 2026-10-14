package com.acme.finance.spendctl.receipt.receiptagreement;

/** How screens and exports show a receipt mapping. */
public record ReceiptMappingView(
        String code,
        String label,
        String discount,
        String activeText,
        String batchSizeText,
        String visibleText,
        String floorValue,
        String pinnedText,
        String glAccountText,
        String counterpartyText,
        String interestRate,
        String statusLabel) {}
