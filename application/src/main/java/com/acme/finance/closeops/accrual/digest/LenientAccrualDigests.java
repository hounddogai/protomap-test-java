package com.acme.finance.closeops.accrual.digest;

public final class LenientAccrualDigests {
    private LenientAccrualDigests() {}

    /** Starts a lenient accrual digest in status open. */
    public static LenientAccrualDigest newLenientAccrualDigest(String code, String name) {
        return new LenientAccrualDigest(code, name, 0, 0, 0.0, 0, 0.0, "", "", LenientAccrualDigestStatus.OPEN);
    }
}
