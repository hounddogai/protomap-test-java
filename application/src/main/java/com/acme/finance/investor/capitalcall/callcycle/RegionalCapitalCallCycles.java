package com.acme.finance.investor.capitalcall.callcycle;

import java.util.HashMap;

public final class RegionalCapitalCallCycles {
    private RegionalCapitalCallCycles() {}

    /** Starts a regional capital call cycle in status planned. */
    public static RegionalCapitalCallCycle newRegionalCapitalCallCycle(String code, String name) {
        return new RegionalCapitalCallCycle(
                code,
                name,
                false,
                0,
                "",
                new HashMap<>(),
                RegionalCapitalCallCycleStatus.PLANNED);
    }
}
