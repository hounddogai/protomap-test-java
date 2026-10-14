package com.acme.finance.cashmgmt.cashposition.positionquota;

/** How screens and exports show a batched cash position request. */
public record BatchedCashPositionRequestView(
        String code,
        String nameText,
        String ledgerCode,
        String expiresAtText,
        String visible,
        String valueDate,
        String versionText,
        String currencyText,
        String statusLabel) {}
