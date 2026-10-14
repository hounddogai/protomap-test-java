package com.acme.finance.fpna.planversion.versionallocation;

/** How screens and exports show a tiered plan version notice. */
public record TieredPlanVersionNoticeView(
        String codeText,
        String title,
        String batchSizeText,
        String costCenterText,
        String expiresAt,
        String approvalLimit,
        String checksumText,
        String summary,
        String maximum,
        String unit,
        String statusLabel) {}
