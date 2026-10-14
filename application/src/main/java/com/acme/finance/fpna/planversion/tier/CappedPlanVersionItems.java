package com.acme.finance.fpna.planversion.tier;

public final class CappedPlanVersionItems {
    private CappedPlanVersionItems() {}

    /** Starts a capped plan version item in status created. */
    public static CappedPlanVersionItem newCappedPlanVersionItem(String code, String label) {
        return new CappedPlanVersionItem(code, label, 0.0, "", "", "", 0.0, CappedPlanVersionItemStatus.CREATED);
    }
}
