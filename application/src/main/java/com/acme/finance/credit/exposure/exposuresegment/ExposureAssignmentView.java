package com.acme.finance.credit.exposure.exposuresegment;

/** How screens and exports show a exposure assignment. */
public record ExposureAssignmentView(
        String code,
        String label,
        String phone,
        String cost,
        String contactEmail,
        String categoryText,
        String statusLabel) {}
