package com.acme.finance.regreport.statutoryreturn.returnestimate;

/** How screens and exports show a strict statutory return ledger. */
public record StrictStatutoryReturnLedgerView(
        String code,
        String title,
        String costCenter,
        String checksum,
        String pinned,
        String thresholdText,
        String batchSizeText,
        String statusLabel) {}
