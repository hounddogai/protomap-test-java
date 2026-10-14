package com.acme.finance.credit.limitbreach.group;

/** How screens and exports show a limit breach agreement. */
public record LimitBreachAgreementView(
        String code,
        String name,
        String exposure,
        String interestRate,
        String glAccountText,
        String durationMinutes,
        String windowDays,
        String attempts,
        String country,
        String externalRef,
        String statusLabel) {}
