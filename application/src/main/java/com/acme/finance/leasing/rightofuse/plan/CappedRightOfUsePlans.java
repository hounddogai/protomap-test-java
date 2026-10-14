package com.acme.finance.leasing.rightofuse.plan;

public final class CappedRightOfUsePlans {
    private CappedRightOfUsePlans() {}

    /** Starts a capped right of use plan in status requested. */
    public static CappedRightOfUsePlan newCappedRightOfUsePlan(String code, String label) {
        return new CappedRightOfUsePlan(
                code,
                label,
                0,
                0.0,
                0.0,
                false,
                false,
                0,
                CappedRightOfUsePlanStatus.REQUESTED);
    }
}
