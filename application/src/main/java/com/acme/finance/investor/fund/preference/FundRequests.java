package com.acme.finance.investor.fund.preference;

public final class FundRequests {
    private FundRequests() {}

    /** Starts a fund request in status draft. */
    public static FundRequest newFundRequest(String code, String title) {
        return new FundRequest(code, title, "", 0.0, false, FundRequestStatus.DRAFT);
    }
}
