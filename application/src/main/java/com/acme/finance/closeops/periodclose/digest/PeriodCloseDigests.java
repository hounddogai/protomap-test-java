package com.acme.finance.closeops.periodclose.digest;

public final class PeriodCloseDigests {
    private PeriodCloseDigests() {}

    /** Starts a period close digest in status draft. */
    public static PeriodCloseDigest newPeriodCloseDigest(String code, String label) {
        return new PeriodCloseDigest(code, label, 0, 0.0, "", 0.0, 0, 0.0, PeriodCloseDigestStatus.DRAFT);
    }
}
