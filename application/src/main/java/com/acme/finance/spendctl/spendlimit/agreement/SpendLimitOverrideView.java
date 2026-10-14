package com.acme.finance.spendctl.spendlimit.agreement;

/** How screens and exports show a spend limit override. */
public record SpendLimitOverrideView(
        String code,
        String title,
        String margin,
        String floorValueText,
        String checksumText,
        String invoiceRef,
        String quantityText,
        String principal,
        String segment,
        String statusLabel) {}
