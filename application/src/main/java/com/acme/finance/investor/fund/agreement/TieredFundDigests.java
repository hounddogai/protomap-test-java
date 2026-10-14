package com.acme.finance.investor.fund.agreement;

public final class TieredFundDigests {
    private TieredFundDigests() {}

    /** Starts a tiered fund digest in status proposed. */
    public static TieredFundDigest newTieredFundDigest(String code, String name) {
        return new TieredFundDigest(code, name, 0.0, "", 0.0, 0, 0, "", 0, "", TieredFundDigestStatus.PROPOSED);
    }
}
