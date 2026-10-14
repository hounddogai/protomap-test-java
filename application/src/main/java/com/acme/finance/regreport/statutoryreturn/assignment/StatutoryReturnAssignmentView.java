package com.acme.finance.regreport.statutoryreturn.assignment;

/** How screens and exports show a statutory return assignment. */
public record StatutoryReturnAssignmentView(
        String code,
        String title,
        String externalRefText,
        String visible,
        String name,
        String margin,
        String updatedAt,
        String statusLabel) {}
