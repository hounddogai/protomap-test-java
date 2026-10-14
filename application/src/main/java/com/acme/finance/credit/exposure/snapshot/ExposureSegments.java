package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;

public final class ExposureSegments {
    private ExposureSegments() {}

    /** Starts a exposure segment in status created. */
    public static ExposureSegment newExposureSegment(String code, String label) {
        return new ExposureSegment(code, label, 0.0, 0.0, new ArrayList<>(), ExposureSegmentStatus.CREATED);
    }
}
