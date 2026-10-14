package com.acme.finance.leasing.rightofuse.useplan;

public final class AdaptiveRightOfUsePlans {
    private AdaptiveRightOfUsePlans() {}

    /** Starts a adaptive right of use plan in status open. */
    public static AdaptiveRightOfUsePlan newAdaptiveRightOfUsePlan(String code, String title) {
        return new AdaptiveRightOfUsePlan(code, title, "", 0.0, 0.0, 0, AdaptiveRightOfUsePlanStatus.OPEN);
    }
}
