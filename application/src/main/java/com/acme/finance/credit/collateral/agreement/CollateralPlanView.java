package com.acme.finance.credit.collateral.agreement;

/** How screens and exports show a collateral plan. */
public record CollateralPlanView(
        String code,
        String title,
        String channel,
        String startsAtText,
        String bookingDateText,
        String description,
        String source,
        String weightText,
        String invoiceRef,
        String statusLabel) {}
