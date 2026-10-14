package com.acme.finance.leasing.amortization.template;

public final class ScheduledAmortizationAssignments {
    private ScheduledAmortizationAssignments() {}

    /** Starts a scheduled amortization assignment in status proposed. */
    public static ScheduledAmortizationAssignment newScheduledAmortizationAssignment(String code, String title) {
        return new ScheduledAmortizationAssignment(
                code,
                title,
                0,
                0,
                0,
                0,
                0,
                0.0,
                "",
                "",
                "",
                ScheduledAmortizationAssignmentStatus.PROPOSED);
    }
}
