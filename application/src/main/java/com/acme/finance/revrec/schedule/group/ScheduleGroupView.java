package com.acme.finance.revrec.schedule.group;

/** How screens and exports show a schedule group. */
public record ScheduleGroupView(
        String codeText,
        String label,
        String externalRefText,
        String ratioText,
        String revision,
        String approvalLimitText,
        String statusLabel) {}
