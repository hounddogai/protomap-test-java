package com.acme.finance.credit.limitbreach.metric;

public final class ManualLimitBreachGroups {
    private ManualLimitBreachGroups() {}

    /** Starts a manual limit breach group in status requested. */
    public static ManualLimitBreachGroup newManualLimitBreachGroup(String code, String title) {
        return new ManualLimitBreachGroup(code, title, 0.0, 0.0, "", ManualLimitBreachGroupStatus.REQUESTED);
    }
}
