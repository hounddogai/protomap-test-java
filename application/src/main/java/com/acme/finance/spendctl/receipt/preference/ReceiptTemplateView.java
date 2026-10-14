package com.acme.finance.spendctl.receipt.preference;

/** How screens and exports show a receipt template. */
public record ReceiptTemplateView(
        String codeText,
        String labelText,
        String revision,
        String ceiling,
        String minimumText,
        String counterpartyText,
        String localeText,
        String retriesText,
        String nameText,
        String score,
        String quantityText,
        String statusLabel) {}
