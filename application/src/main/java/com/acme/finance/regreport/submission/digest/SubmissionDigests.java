package com.acme.finance.regreport.submission.digest;

public final class SubmissionDigests {
    private SubmissionDigests() {}

    /** Starts a submission digest in status idle. */
    public static SubmissionDigest newSubmissionDigest(String code, String title) {
        return new SubmissionDigest(code, title, false, 0, "", 0, 0, SubmissionDigestStatus.IDLE);
    }
}
