package com.acme.finance.leasing.amortization.notice;

public final class AmortizationAssignments {
    private AmortizationAssignments() {}

    /** Starts a amortization assignment in status open. */
    public static AmortizationAssignment newAmortizationAssignment(String code, String label) {
        return new AmortizationAssignment(code, label, "", 0.0, "", 0.0, AmortizationAssignmentStatus.OPEN);
    }
}
