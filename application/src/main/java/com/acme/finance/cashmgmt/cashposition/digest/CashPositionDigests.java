package com.acme.finance.cashmgmt.cashposition.digest;

public final class CashPositionDigests {
    private CashPositionDigests() {}

    /** Starts a cash position digest in status draft. */
    public static CashPositionDigest newCashPositionDigest(String code, String title) {
        return new CashPositionDigest(code, title, "", "", 0.0, 0.0, CashPositionDigestStatus.DRAFT);
    }
}
