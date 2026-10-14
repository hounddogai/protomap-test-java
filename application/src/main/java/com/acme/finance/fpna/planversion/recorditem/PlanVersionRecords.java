package com.acme.finance.fpna.planversion.recorditem;

public final class PlanVersionRecords {
    private PlanVersionRecords() {}

    /** Starts a plan version record in status created. */
    public static PlanVersionRecord newPlanVersionRecord(String code, String title) {
        return new PlanVersionRecord(code, title, "", 0.0, 0, 0.0, 0, 0, 0, PlanVersionRecordStatus.CREATED);
    }
}
