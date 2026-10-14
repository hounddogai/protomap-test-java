package com.acme.finance.spendctl.policybreach.assignment;

public final class WeightedPolicyBreachSummaries {
    private WeightedPolicyBreachSummaries() {}

    /** Starts a weighted policy breach summary in status new. */
    public static WeightedPolicyBreachSummary newWeightedPolicyBreachSummary(String code, String title) {
        return new WeightedPolicyBreachSummary(
                code,
                title,
                0,
                false,
                "",
                "",
                0.0,
                0,
                0.0,
                0.0,
                WeightedPolicyBreachSummaryStatus.NEW);
    }
}
