package com.acme.finance.credit.limitbreach.group;

public final class LimitBreachGroups {
    private LimitBreachGroups() {}

    /** Starts a limit breach group in status created. */
    public static LimitBreachGroup newLimitBreachGroup(String code, String label) {
        return new LimitBreachGroup(code, label, 0, 0.0, "", 0, LimitBreachGroupStatus.CREATED);
    }
}
