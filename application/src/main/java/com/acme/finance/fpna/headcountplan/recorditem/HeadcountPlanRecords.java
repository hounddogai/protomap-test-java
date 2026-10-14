package com.acme.finance.fpna.headcountplan.recorditem;

public final class HeadcountPlanRecords {
    private HeadcountPlanRecords() {}

    /** Starts a headcount plan record in status created. */
    public static HeadcountPlanRecord newHeadcountPlanRecord(String code, String label) {
        return new HeadcountPlanRecord(code, label, "", "", 0.0, 0.0, 0, 0, HeadcountPlanRecordStatus.CREATED);
    }
}
