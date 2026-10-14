package com.acme.finance.fpna.planversion.preference;

/** How screens and exports show a global plan version preference. */
public record GlobalPlanVersionPreferenceView(
        String codeText,
        String name,
        String description,
        String retriesText,
        String batchSize,
        String amount,
        String externalRefText,
        String maximum,
        String score,
        String statusLabel) {}
