package com.acme.finance.closeops.accrual.accrualassignment;

public final class ManualAccrualDigests {
    private ManualAccrualDigests() {}

    /** Starts a manual accrual digest in status idle. */
    public static ManualAccrualDigest newManualAccrualDigest(String code, String name) {
        return new ManualAccrualDigest(code, name, 0, "", 0, "", "", ManualAccrualDigestStatus.IDLE);
    }
}
