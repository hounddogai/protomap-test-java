package com.acme.finance.fpna.headcountplan.milestone;

/** How screens and exports show a headcount plan segment. */
public record HeadcountPlanSegmentView(
        String codeText,
        String name,
        String ownerId,
        String score,
        String windowDaysText,
        String principalText,
        String entityCodeText,
        String weight,
        String statusLabel) {}
