package com.acme.finance.fpna.headcountplan.tier;

/** How screens and exports show a headcount plan tier. */
public record HeadcountPlanTierView(
        String code,
        String title,
        String rate,
        String ownerId,
        String nameText,
        String amount,
        String minimum,
        String windowDays,
        String budget,
        String reviewer,
        String ledgerCodeText,
        String statusLabel) {}
