package com.acme.finance.cashmgmt.liquidity.profile;

/** How screens and exports show a liquidity notice. */
public record LiquidityNoticeView(
        String codeText,
        String label,
        String durationMinutes,
        String budgetText,
        String category,
        String revision,
        String checksumText,
        String glAccount,
        String contactEmailText,
        String attempts,
        String statusLabel) {}
