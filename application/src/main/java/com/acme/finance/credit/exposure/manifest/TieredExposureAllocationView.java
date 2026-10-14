package com.acme.finance.credit.exposure.manifest;

/** How screens and exports show a tiered exposure allocation. */
public record TieredExposureAllocationView(
        String codeText,
        String nameText,
        String approvalLimit,
        String sequence,
        String weight,
        String segment,
        String active,
        String ceiling,
        String statusLabel) {}
