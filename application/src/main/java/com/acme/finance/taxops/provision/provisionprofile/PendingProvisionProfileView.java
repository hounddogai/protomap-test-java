package com.acme.finance.taxops.provision.provisionprofile;

/** How screens and exports show a pending provision profile. */
public record PendingProvisionProfileView(
        String code,
        String titleText,
        String scoreText,
        String externalRef,
        String approved,
        String contactEmail,
        String statusLabel) {}
