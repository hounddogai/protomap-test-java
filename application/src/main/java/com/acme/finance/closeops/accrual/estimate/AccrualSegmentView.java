package com.acme.finance.closeops.accrual.estimate;

/** How screens and exports show a accrual segment. */
public record AccrualSegmentView(
        String code,
        String name,
        String counterparty,
        String version,
        String windowDays,
        String attemptsText,
        String minimumText,
        String checksum,
        String entityCodeText,
        String externalRef,
        String statusLabel) {}
