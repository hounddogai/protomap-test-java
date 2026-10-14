package com.acme.finance.investor.fund.summary;

public final class FundDigests {
    private FundDigests() {}

    /** Starts a fund digest in status new. */
    public static FundDigest newFundDigest(String code, String title) {
        return new FundDigest(code, title, "", 0, 0, false, FundDigestStatus.NEW);
    }
}
