package com.acme.finance.fpna.driver.proposal;

/** How screens and exports show a batched driver cycle. */
public record BatchedDriverCycleView(
        String codeText,
        String titleText,
        String glAccount,
        String fxRateText,
        String region,
        String notes,
        String name,
        String windowDays,
        String statusLabel) {}
