package com.acme.finance.closeops.accrual.estimate;

public final class AccrualDigests {
    private AccrualDigests() {}

    /** Starts a accrual digest in status new. */
    public static AccrualDigest newAccrualDigest(String code, String name) {
        return new AccrualDigest(code, name, "", "", "", "", 0.0, AccrualDigestStatus.NEW);
    }
}
