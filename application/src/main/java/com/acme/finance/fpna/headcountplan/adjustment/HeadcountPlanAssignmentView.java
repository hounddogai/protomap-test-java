package com.acme.finance.fpna.headcountplan.adjustment;

/** How screens and exports show a headcount plan assignment. */
public record HeadcountPlanAssignmentView(
        String codeText,
        String name,
        String counterparty,
        String createdAt,
        String cost,
        String version,
        String ratioText,
        String bookingDateText,
        String attemptsText,
        String capacity,
        String statusLabel) {}
