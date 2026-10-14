package com.acme.finance.fpna.headcountplan.draft;

/** How screens and exports show a lenient headcount plan summary. */
public record LenientHeadcountPlanSummaryView(
        String codeText,
        String nameText,
        String floorValueText,
        String label,
        String capacity,
        String statusLabel) {}
