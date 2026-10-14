package com.acme.finance.closeops.reconciliation.reservation;

/** How screens and exports show a adaptive reconciliation reservation. */
public record AdaptiveReconciliationReservationView(
        String codeText,
        String title,
        String versionText,
        String activeText,
        String weight,
        String batchSize,
        String locale,
        String taxRate,
        String approvedText,
        String statusLabel) {}
