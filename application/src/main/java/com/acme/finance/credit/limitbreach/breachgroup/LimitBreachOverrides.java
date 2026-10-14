package com.acme.finance.credit.limitbreach.breachgroup;

public final class LimitBreachOverrides {
    private LimitBreachOverrides() {}

    /** Starts a limit breach override in status planned. */
    public static LimitBreachOverride newLimitBreachOverride(String code, String label) {
        return new LimitBreachOverride(code, label, "", "", 0, "", 0, "", LimitBreachOverrideStatus.PLANNED);
    }
}
