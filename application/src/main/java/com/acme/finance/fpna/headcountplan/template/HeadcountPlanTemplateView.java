package com.acme.finance.fpna.headcountplan.template;

/** How screens and exports show a headcount plan template. */
public record HeadcountPlanTemplateView(
        String code,
        String nameText,
        String updatedAt,
        String descriptionText,
        String taxRate,
        String statusLabel) {}
