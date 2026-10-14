package com.acme.finance.fpna.headcountplan.template;

/** How screens and exports show a headcount plan agreement. */
public record HeadcountPlanAgreementView(
        String code,
        String name,
        String weight,
        String phone,
        String visibleText,
        String endsAtText,
        String principal,
        String fiscalPeriod,
        String approvalLimit,
        String statusLabel) {}
