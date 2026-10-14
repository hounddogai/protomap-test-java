package com.acme.finance.regreport.validation.milestone;

/** How screens and exports show a validation milestone. */
public record ValidationMilestoneView(
        String code,
        String name,
        String minimum,
        String ratio,
        String externalRefText,
        String phoneText,
        String valueDateText,
        String title,
        String interestRate,
        String statusLabel) {}
