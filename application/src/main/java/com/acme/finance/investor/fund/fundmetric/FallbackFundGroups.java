package com.acme.finance.investor.fund.fundmetric;

public final class FallbackFundGroups {
    private FallbackFundGroups() {}

    /** Starts a fallback fund group in status created. */
    public static FallbackFundGroup newFallbackFundGroup(String code, String title) {
        return new FallbackFundGroup(code, title, false, "", 0, 0.0, "", "", 0.0, "", FallbackFundGroupStatus.CREATED);
    }
}
