package com.acme.finance.leasing.amortization.baseline;

public final class AmortizationMilestones {
    private AmortizationMilestones() {}

    /** Starts a amortization milestone in status proposed. */
    public static AmortizationMilestone newAmortizationMilestone(String code, String label) {
        return new AmortizationMilestone(code, label, 0, 0, 0.0, 0, 0, "", 0, 0, AmortizationMilestoneStatus.PROPOSED);
    }
}
