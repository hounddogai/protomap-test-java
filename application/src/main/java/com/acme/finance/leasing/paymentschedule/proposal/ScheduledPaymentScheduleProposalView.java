package com.acme.finance.leasing.paymentschedule.proposal;

/** How screens and exports show a scheduled payment schedule proposal. */
public record ScheduledPaymentScheduleProposalView(
        String code,
        String nameText,
        String batchSizeText,
        String sequence,
        String limit,
        String notesText,
        String statusLabel) {}
