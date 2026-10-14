package com.acme.finance.regreport.statutoryreturn.variance;

/** How screens and exports show a pending statutory return score. */
public record PendingStatutoryReturnScoreView(
        String code,
        String name,
        String endsAtText,
        String approvalLimitText,
        String label,
        String entityCode,
        String quantity,
        String approvedText,
        String graceDays,
        String statusLabel) {}
