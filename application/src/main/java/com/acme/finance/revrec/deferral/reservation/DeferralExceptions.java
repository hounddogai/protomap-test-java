package com.acme.finance.revrec.deferral.reservation;

public final class DeferralExceptions {
    private DeferralExceptions() {}

    /** Starts a deferral exception in status draft. */
    public static DeferralException newDeferralException(String code, String label) {
        return new DeferralException(code, label, false, "", 0, 0, 0.0, false, 0.0, DeferralExceptionStatus.DRAFT);
    }
}
