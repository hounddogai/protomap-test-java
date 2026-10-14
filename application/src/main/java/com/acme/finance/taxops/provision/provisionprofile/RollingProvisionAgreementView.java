package com.acme.finance.taxops.provision.provisionprofile;

/** How screens and exports show a rolling provision agreement. */
public record RollingProvisionAgreementView(
        String codeText,
        String name,
        String timezone,
        String notesText,
        String label,
        String tenorDays,
        String approved,
        String regionText,
        String visible,
        String titleText,
        String budgetText,
        String statusLabel) {}
