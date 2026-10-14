package com.acme.finance.fpna.planversion.allocation;

public final class PendingPlanVersionItems {
    private PendingPlanVersionItems() {}

    /** Starts a pending plan version item in status idle. */
    public static PendingPlanVersionItem newPendingPlanVersionItem(String code, String title) {
        return new PendingPlanVersionItem(code, title, 0, 0, 0, false, "", false, 0, PendingPlanVersionItemStatus.IDLE);
    }
}
