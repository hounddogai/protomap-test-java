package com.acme.finance.taxops.provision.schedule;

/** How screens and exports show a provision agreement. */
public record ProvisionAgreementView(
        String code,
        String name,
        String floorValue,
        String endsAt,
        String quantity,
        String costCenter,
        String createdAtText,
        String summaryText,
        String margin,
        String limitText,
        String statusLabel) {}
