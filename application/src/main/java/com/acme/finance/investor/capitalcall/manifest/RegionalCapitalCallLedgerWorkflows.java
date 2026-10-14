package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalCapitalCallLedgerWorkflows {
    private RegionalCapitalCallLedgerWorkflows() {}

    public static RegionalCapitalCallLedgerDesk newRegionalCapitalCallLedgerDesk(RegionalCapitalCallLedgerStore store, Clock clock) {
        return new RegionalCapitalCallLedgerDesk(
                store,
                RegionalCapitalCallLedgerRules.defaultRegionalCapitalCallLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
