package com.acme.finance.credit.exposure.segment;

public final class BatchedExposureSegments {
    private BatchedExposureSegments() {}

    /** Starts a batched exposure segment in status planned. */
    public static BatchedExposureSegment newBatchedExposureSegment(String code, String label) {
        return new BatchedExposureSegment(
                code,
                label,
                false,
                0.0,
                "",
                0.0,
                "",
                0.0,
                0.0,
                "",
                BatchedExposureSegmentStatus.PLANNED);
    }
}
