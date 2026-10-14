package com.acme.finance.investor.fund.target;

public final class FundMappings {
    private FundMappings() {}

    /** Starts a fund mapping in status proposed. */
    public static FundMapping newFundMapping(String code, String label) {
        return new FundMapping(code, label, "", 0.0, 0, 0.0, 0, FundMappingStatus.PROPOSED);
    }
}
