package com.acme.finance.credit.exposure.manifest;

/** How screens and exports show a exposure manifest. */
public record ExposureManifestView(
        String code,
        String labelText,
        String titleText,
        String batchSizeText,
        String budget,
        String notes,
        String weight,
        String margin,
        String priorityText,
        String statusLabel) {}
