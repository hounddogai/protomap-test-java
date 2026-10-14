package com.acme.finance.spendctl.policybreach.metric;

public final class PolicyBreachSummaries {
    private PolicyBreachSummaries() {}

    /** Starts a policy breach summary in status draft. */
    public static PolicyBreachSummary newPolicyBreachSummary(String code, String title) {
        return new PolicyBreachSummary(code, title, 0, 0.0, 0, PolicyBreachSummaryStatus.DRAFT);
    }
}
