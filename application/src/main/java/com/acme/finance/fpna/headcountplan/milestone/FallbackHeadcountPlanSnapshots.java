package com.acme.finance.fpna.headcountplan.milestone;

public final class FallbackHeadcountPlanSnapshots {
    private FallbackHeadcountPlanSnapshots() {}

    /** Starts a fallback headcount plan snapshot in status planned. */
    public static FallbackHeadcountPlanSnapshot newFallbackHeadcountPlanSnapshot(String code, String name) {
        return new FallbackHeadcountPlanSnapshot(
                code,
                name,
                0,
                0.0,
                "",
                0,
                FallbackHeadcountPlanSnapshotStatus.PLANNED);
    }
}
