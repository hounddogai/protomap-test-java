package com.acme.finance.regreport.statutoryreturn.assignment;

/** How screens and exports show a seasonal statutory return ledger. */
public record SeasonalStatutoryReturnLedgerView(
        String code,
        String label,
        String interestRateText,
        String checksum,
        String durationMinutes,
        String costCenter,
        String name,
        String ownerId,
        String ledgerCode,
        String visible,
        String statusLabel) {}
