package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;

public final class RollingFundWindows {
    private RollingFundWindows() {}

    /** Starts a rolling fund window in status requested. */
    public static RollingFundWindow newRollingFundWindow(String code, String name) {
        return new RollingFundWindow(
                code,
                name,
                0,
                "",
                false,
                0.0,
                new ArrayList<>(),
                RollingFundWindowStatus.REQUESTED);
    }
}
