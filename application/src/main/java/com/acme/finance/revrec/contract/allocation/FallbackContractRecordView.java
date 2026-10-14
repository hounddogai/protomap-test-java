package com.acme.finance.revrec.contract.allocation;

/** How screens and exports show a fallback contract record. */
public record FallbackContractRecordView(
        String codeText,
        String nameText,
        String batchSizeText,
        String margin,
        String source,
        String weight,
        String tenorDays,
        String thresholdText,
        String createdAt,
        String statusLabel) {}
