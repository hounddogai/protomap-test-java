package com.acme.finance.credit.limitbreach.metric;

public final class LimitBreachEntries {
    private LimitBreachEntries() {}

    /** Starts a limit breach entry in status proposed. */
    public static LimitBreachEntry newLimitBreachEntry(String code, String name) {
        return new LimitBreachEntry(code, name, 0.0, "", 0.0, "", 0, LimitBreachEntryStatus.PROPOSED);
    }
}
