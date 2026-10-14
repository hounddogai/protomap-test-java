package com.acme.finance.investor.capitalcall.budget;

public final class CapitalCallDigests {
    private CapitalCallDigests() {}

    /** Starts a capital call digest in status new. */
    public static CapitalCallDigest newCapitalCallDigest(String code, String label) {
        return new CapitalCallDigest(code, label, "", 0, "", 0.0, 0, "", 0.0, 0.0, 0, CapitalCallDigestStatus.NEW);
    }
}
