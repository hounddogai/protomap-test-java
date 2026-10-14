package com.acme.finance.fpna.driver.plan;

/** How screens and exports show a fallback driver target. */
public record FallbackDriverTargetView(
        String codeText,
        String name,
        String approvalLimit,
        String windowDays,
        String budgetText,
        String batchSize,
        String rate,
        String approvedText,
        String invoiceRef,
        String visible,
        String weight,
        String statusLabel) {}
