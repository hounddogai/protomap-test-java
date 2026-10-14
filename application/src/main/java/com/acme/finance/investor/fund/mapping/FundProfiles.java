package com.acme.finance.investor.fund.mapping;

public final class FundProfiles {
    private FundProfiles() {}

    /** Starts a fund profile in status created. */
    public static FundProfile newFundProfile(String code, String name) {
        return new FundProfile(code, name, 0, "", 0.0, 0, FundProfileStatus.CREATED);
    }
}
