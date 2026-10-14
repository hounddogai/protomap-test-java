package com.acme.finance.regreport.filing.variance;

/** How screens and exports show a filing request. */
public record FilingRequestView(
        String code,
        String label,
        String discountText,
        String valueDate,
        String checksum,
        String taxRate,
        String costCenter,
        String statusLabel) {}
