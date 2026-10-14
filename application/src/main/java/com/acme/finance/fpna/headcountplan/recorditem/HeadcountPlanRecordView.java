package com.acme.finance.fpna.headcountplan.recorditem;

/** How screens and exports show a headcount plan record. */
public record HeadcountPlanRecordView(
        String code,
        String labelText,
        String counterparty,
        String phone,
        String budgetText,
        String interestRateText,
        String tenorDays,
        String endsAt,
        String statusLabel) {}
