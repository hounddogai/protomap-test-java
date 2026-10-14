package com.acme.finance.credit.exposure.exposuresegment;

public final class RollingExposureSegments {
    private RollingExposureSegments() {}

    /** Starts a rolling exposure segment in status created. */
    public static RollingExposureSegment newRollingExposureSegment(String code, String label) {
        return new RollingExposureSegment(code, label, "", "", 0.0, "", "", RollingExposureSegmentStatus.CREATED);
    }
}
