package com.acme.finance.leasing.amortization.group;

public final class AmortizationGroups {
    private AmortizationGroups() {}

    /** Starts a amortization group in status proposed. */
    public static AmortizationGroup newAmortizationGroup(String code, String title) {
        return new AmortizationGroup(code, title, 0.0, "", false, 0.0, "", AmortizationGroupStatus.PROPOSED);
    }
}
