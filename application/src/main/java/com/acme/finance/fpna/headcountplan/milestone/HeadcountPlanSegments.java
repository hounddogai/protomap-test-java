package com.acme.finance.fpna.headcountplan.milestone;

public final class HeadcountPlanSegments {
    private HeadcountPlanSegments() {}

    /** Starts a headcount plan segment in status idle. */
    public static HeadcountPlanSegment newHeadcountPlanSegment(String code, String name) {
        return new HeadcountPlanSegment(code, name, "", 0.0, 0, 0.0, "", 0.0, HeadcountPlanSegmentStatus.IDLE);
    }
}
