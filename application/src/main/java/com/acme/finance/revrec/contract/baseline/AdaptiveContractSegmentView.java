package com.acme.finance.revrec.contract.baseline;

/** How screens and exports show a adaptive contract segment. */
public record AdaptiveContractSegmentView(
        String code,
        String label,
        String durationMinutes,
        String notesText,
        String threshold,
        String marginText,
        String windowDaysText,
        String segment,
        String approvedText,
        String limitText,
        String statusLabel) {}
