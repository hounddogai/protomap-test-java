package com.acme.finance.credit.collateral.digest;

/** How screens and exports show a collateral notice. */
public record CollateralNoticeView(
        String code,
        String labelText,
        String amount,
        String timezone,
        String priorityText,
        String statusLabel) {}
