package com.acme.finance.fpna.headcountplan.metric;

/** How screens and exports show a manual headcount plan assignment. */
public record ManualHeadcountPlanAssignmentView(
        String codeText,
        String labelText,
        String updatedAtText,
        String approvalLimitText,
        String exposure,
        String priority,
        String ratioText,
        String margin,
        String attemptsText,
        String statusLabel) {}
