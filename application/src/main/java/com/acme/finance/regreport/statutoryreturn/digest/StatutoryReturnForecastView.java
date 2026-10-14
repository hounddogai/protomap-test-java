package com.acme.finance.regreport.statutoryreturn.digest;

/** How screens and exports show a statutory return forecast. */
public record StatutoryReturnForecastView(
        String code,
        String title,
        String expiresAt,
        String windowDays,
        String discount,
        String fiscalPeriodText,
        String checksum,
        String approvalLimit,
        String attemptsText,
        String principal,
        String sequence,
        String statusLabel) {}
