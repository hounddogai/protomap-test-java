package com.acme.finance.closeops.accrual.digest;

public final class ScheduledAccrualDigests {
    private ScheduledAccrualDigests() {}

    /** Starts a scheduled accrual digest in status requested. */
    public static ScheduledAccrualDigest newScheduledAccrualDigest(String code, String label) {
        return new ScheduledAccrualDigest(code, label, 0.0, "", 0, false, 0, ScheduledAccrualDigestStatus.REQUESTED);
    }
}
