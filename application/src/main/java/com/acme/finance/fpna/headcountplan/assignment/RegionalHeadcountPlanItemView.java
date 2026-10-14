package com.acme.finance.fpna.headcountplan.assignment;

/** How screens and exports show a regional headcount plan item. */
public record RegionalHeadcountPlanItemView(
        String codeText,
        String label,
        String phoneText,
        String activeText,
        String weight,
        String costText,
        String archivedText,
        String statusLabel) {}
