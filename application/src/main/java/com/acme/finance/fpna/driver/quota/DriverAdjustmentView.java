package com.acme.finance.fpna.driver.quota;

/** How screens and exports show a driver adjustment. */
public record DriverAdjustmentView(
        String codeText,
        String title,
        String checksum,
        String graceDays,
        String pinned,
        String reviewerText,
        String batchSize,
        String statusLabel) {}
