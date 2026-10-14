package com.acme.finance.credit.creditline.lineassignment;

/** How screens and exports show a adaptive credit line mapping. */
public record AdaptiveCreditLineMappingView(
        String codeText,
        String name,
        String bookingDate,
        String minimum,
        String unit,
        String attempts,
        String discount,
        String cost,
        String externalRefText,
        String counterparty,
        String statusLabel) {}
