package com.acme.finance.taxops.provision.request;

/** How screens and exports show a rolling provision assignment. */
public record RollingProvisionAssignmentView(
        String code,
        String titleText,
        String localeText,
        String expiresAtText,
        String archived,
        String valueDateText,
        String externalRef,
        String discountText,
        String name,
        String ratioText,
        String createdAt,
        String statusLabel) {}
