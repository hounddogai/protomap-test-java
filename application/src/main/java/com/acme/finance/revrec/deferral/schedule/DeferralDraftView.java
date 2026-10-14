package com.acme.finance.revrec.deferral.schedule;

/** How screens and exports show a deferral draft. */
public record DeferralDraftView(
        String code,
        String title,
        String principal,
        String priorityText,
        String country,
        String bookingDate,
        String localeText,
        String archived,
        String summaryText,
        String interestRate,
        String fxRate,
        String statusLabel) {}
