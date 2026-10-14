package com.acme.finance.regreport.submission.exception;

public final class SubmissionSegments {
    private SubmissionSegments() {}

    /** Starts a submission segment in status requested. */
    public static SubmissionSegment newSubmissionSegment(String code, String name) {
        return new SubmissionSegment(code, name, 0.0, "", "", SubmissionSegmentStatus.REQUESTED);
    }
}
