package com.acme.finance.credit.limitbreach.checkpoint;

public final class RollingLimitBreachOverrides {
    private RollingLimitBreachOverrides() {}

    /** Starts a rolling limit breach override in status planned. */
    public static RollingLimitBreachOverride newRollingLimitBreachOverride(String code, String name) {
        return new RollingLimitBreachOverride(
                code,
                name,
                "",
                0.0,
                "",
                0.0,
                0.0,
                0.0,
                "",
                RollingLimitBreachOverrideStatus.PLANNED);
    }
}
