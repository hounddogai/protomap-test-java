package com.acme.finance.revrec.contract.profile;

/** How screens and exports show a contract profile. */
public record ContractProfileView(
        String code,
        String title,
        String rateText,
        String principal,
        String interestRateText,
        String priority,
        String graceDays,
        String descriptionText,
        String taxRate,
        String checksum,
        String statusLabel) {}
