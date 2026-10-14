package com.acme.finance.credit.covenant.agreement;

/** How screens and exports show a covenant agreement. */
public record CovenantAgreementView(
        String code,
        String label,
        String valueDateText,
        String budget,
        String externalRef,
        String windowDays,
        String createdAt,
        String maximumText,
        String updatedAt,
        String statusLabel) {}
