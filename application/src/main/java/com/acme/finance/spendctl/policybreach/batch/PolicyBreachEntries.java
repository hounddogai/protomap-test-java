package com.acme.finance.spendctl.policybreach.batch;

public final class PolicyBreachEntries {
    private PolicyBreachEntries() {}

    /** Starts a policy breach entry in status open. */
    public static PolicyBreachEntry newPolicyBreachEntry(String code, String title) {
        return new PolicyBreachEntry(code, title, 0, 0.0, 0, "", "", PolicyBreachEntryStatus.OPEN);
    }
}
