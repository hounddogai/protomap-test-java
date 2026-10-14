package com.acme.finance.investor.capitalcall.window;

public final class TieredCapitalCallDigests {
    private TieredCapitalCallDigests() {}

    /** Starts a tiered capital call digest in status created. */
    public static TieredCapitalCallDigest newTieredCapitalCallDigest(String code, String label) {
        return new TieredCapitalCallDigest(
                code,
                label,
                "",
                0.0,
                0,
                0.0,
                "",
                0,
                0.0,
                TieredCapitalCallDigestStatus.CREATED);
    }
}
