package com.acme.finance.investor.fund.fundsnapshot;

/** How screens and exports show a strict fund snapshot. */
public record StrictFundSnapshotView(
        String codeText,
        String titleText,
        String principalText,
        String endsAt,
        String priority,
        String invoiceRef,
        String statusLabel) {}
