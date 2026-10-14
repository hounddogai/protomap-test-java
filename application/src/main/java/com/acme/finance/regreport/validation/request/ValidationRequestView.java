package com.acme.finance.regreport.validation.request;

/** How screens and exports show a validation request. */
public record ValidationRequestView(
        String code,
        String title,
        String graceDays,
        String maximum,
        String threshold,
        String exposure,
        String description,
        String margin,
        String capacity,
        String versionText,
        String principal,
        String statusLabel) {}
