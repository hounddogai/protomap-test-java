package com.acme.finance.cashmgmt.liquidity.quota;

/** How screens and exports show a liquidity quota. */
public record LiquidityQuotaView(
        String code,
        String label,
        String approvedText,
        String amount,
        String ledgerCode,
        String title,
        String approvalLimit,
        String createdAtText,
        String active,
        String countryText,
        String unitText,
        String statusLabel) {}
