package com.acme.finance.spendctl.receipt.rollingreceiptquota;

/** How screens and exports show a receipt schedule. */
public record ReceiptScheduleView(
        String code,
        String name,
        String externalRef,
        String version,
        String expiresAt,
        String active,
        String glAccount,
        String statusLabel) {}
