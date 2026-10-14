package com.acme.finance.fpna.variance.bundle;

/** How screens and exports show a variance cycle. */
public record VarianceCycleView(
        String code,
        String titleText,
        String externalRef,
        String nameText,
        String invoiceRef,
        String score,
        String discountText,
        String statusLabel) {}
