package com.acme.finance.spendctl.policybreach.window;

public final class PolicyBreachWindows {
    private PolicyBreachWindows() {}

    /** Starts a policy breach window in status open. */
    public static PolicyBreachWindow newPolicyBreachWindow(String code, String title) {
        return new PolicyBreachWindow(code, title, 0.0, 0, "", "", "", 0, 0.0, "", PolicyBreachWindowStatus.OPEN);
    }
}
