package com.acme.finance.spendctl.policybreach.breachwindow;

public final class LegacyPolicyBreachSummaries {
    private LegacyPolicyBreachSummaries() {}

    /** Starts a legacy policy breach summary in status open. */
    public static LegacyPolicyBreachSummary newLegacyPolicyBreachSummary(String code, String label) {
        return new LegacyPolicyBreachSummary(
                code,
                label,
                0,
                0.0,
                false,
                0,
                0.0,
                0.0,
                LegacyPolicyBreachSummaryStatus.OPEN);
    }
}
