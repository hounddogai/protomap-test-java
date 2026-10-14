package com.acme.finance.fpna.headcountplan.recorditem;

public final class HeadcountPlanSnapshots {
    private HeadcountPlanSnapshots() {}

    /** Starts a headcount plan snapshot in status created. */
    public static HeadcountPlanSnapshot newHeadcountPlanSnapshot(String code, String label) {
        return new HeadcountPlanSnapshot(
                code,
                label,
                0,
                0,
                "",
                "",
                "",
                "",
                0.0,
                "",
                "",
                HeadcountPlanSnapshotStatus.CREATED);
    }
}
