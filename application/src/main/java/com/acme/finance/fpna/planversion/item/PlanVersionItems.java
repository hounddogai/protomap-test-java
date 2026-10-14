package com.acme.finance.fpna.planversion.item;

public final class PlanVersionItems {
    private PlanVersionItems() {}

    /** Starts a plan version item in status open. */
    public static PlanVersionItem newPlanVersionItem(String code, String name) {
        return new PlanVersionItem(code, name, 0.0, 0, false, 0.0, 0.0, "", false, PlanVersionItemStatus.OPEN);
    }
}
