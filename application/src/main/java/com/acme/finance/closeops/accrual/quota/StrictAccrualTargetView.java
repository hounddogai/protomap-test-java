package com.acme.finance.closeops.accrual.quota;

/** How screens and exports show a strict accrual target. */
public record StrictAccrualTargetView(
        String codeText,
        String title,
        String attempts,
        String ceiling,
        String version,
        String taxRateText,
        String priority,
        String cost,
        String limit,
        String counterparty,
        String statusLabel) {}
