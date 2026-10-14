package com.acme.finance.leasing.rightofuse.snapshot;

public final class RightOfUsePlans {
    private RightOfUsePlans() {}

    /** Starts a right of use plan in status draft. */
    public static RightOfUsePlan newRightOfUsePlan(String code, String label) {
        return new RightOfUsePlan(code, label, 0, 0.0, 0, "", 0.0, false, "", "", RightOfUsePlanStatus.DRAFT);
    }
}
