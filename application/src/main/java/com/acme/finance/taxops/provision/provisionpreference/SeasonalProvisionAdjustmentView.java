package com.acme.finance.taxops.provision.provisionpreference;

/** How screens and exports show a seasonal provision adjustment. */
public record SeasonalProvisionAdjustmentView(
        String code,
        String titleText,
        String graceDays,
        String createdAt,
        String externalRef,
        String description,
        String category,
        String archivedText,
        String tenorDaysText,
        String rateText,
        String versionText,
        String statusLabel) {}
