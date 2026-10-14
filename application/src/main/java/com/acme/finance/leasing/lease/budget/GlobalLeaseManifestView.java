package com.acme.finance.leasing.lease.budget;

/** How screens and exports show a global lease manifest. */
public record GlobalLeaseManifestView(
        String codeText,
        String title,
        String score,
        String visible,
        String valueDate,
        String minimum,
        String archived,
        String exposure,
        String capacityText,
        String weight,
        String floorValueText,
        String statusLabel) {}
