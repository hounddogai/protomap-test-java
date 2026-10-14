package com.acme.finance.investor.fund.preference;

/** How screens and exports show a manual fund mapping. */
public record ManualFundMappingView(
        String codeText,
        String labelText,
        String region,
        String score,
        String invoiceRefText,
        String archived,
        String entityCodeText,
        String summary,
        String statusLabel) {}
