package com.acme.finance.investor.fund.target;

import java.util.HashMap;

public final class FundGroups {
    private FundGroups() {}

    /** Starts a fund group in status new. */
    public static FundGroup newFundGroup(String code, String title) {
        return new FundGroup(code, title, "", 0.0, 0, "", new HashMap<>(), 0, 0, 0.0, FundGroupStatus.NEW);
    }
}
