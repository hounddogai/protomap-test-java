package com.acme.finance.spendctl.policybreach.window;

public final class PolicyBreachRequests {
    private PolicyBreachRequests() {}

    /** Starts a policy breach request in status open. */
    public static PolicyBreachRequest newPolicyBreachRequest(String code, String title) {
        return new PolicyBreachRequest(code, title, "", "", "", "", 0.0, 0.0, 0.0, "", PolicyBreachRequestStatus.OPEN);
    }
}
