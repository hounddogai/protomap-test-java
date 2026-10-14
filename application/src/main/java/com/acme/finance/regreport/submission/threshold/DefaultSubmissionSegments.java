package com.acme.finance.regreport.submission.threshold;

public final class DefaultSubmissionSegments {
    private DefaultSubmissionSegments() {}

    /** Starts a default submission segment in status created. */
    public static DefaultSubmissionSegment newDefaultSubmissionSegment(String code, String title) {
        return new DefaultSubmissionSegment(
                code,
                title,
                0,
                "",
                "",
                0.0,
                "",
                0,
                0,
                0,
                0.0,
                DefaultSubmissionSegmentStatus.CREATED);
    }
}
