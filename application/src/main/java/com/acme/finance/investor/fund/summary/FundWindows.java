package com.acme.finance.investor.fund.summary;

import java.util.HashMap;

public final class FundWindows {
    private FundWindows() {}

    /** Starts a fund window in status requested. */
    public static FundWindow newFundWindow(String code, String label) {
        return new FundWindow(code, label, false, "", new HashMap<>(), 0, FundWindowStatus.REQUESTED);
    }
}
