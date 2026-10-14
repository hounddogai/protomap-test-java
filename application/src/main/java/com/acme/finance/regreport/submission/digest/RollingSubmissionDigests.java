package com.acme.finance.regreport.submission.digest;

public final class RollingSubmissionDigests {
    private RollingSubmissionDigests() {}

    /** Starts a rolling submission digest in status created. */
    public static RollingSubmissionDigest newRollingSubmissionDigest(String code, String name) {
        return new RollingSubmissionDigest(
                code,
                name,
                0.0,
                false,
                "",
                0,
                0.0,
                0.0,
                "",
                0.0,
                RollingSubmissionDigestStatus.CREATED);
    }
}
