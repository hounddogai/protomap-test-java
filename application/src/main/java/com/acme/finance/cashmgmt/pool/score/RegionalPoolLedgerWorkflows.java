package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalPoolLedgerWorkflows {
    private RegionalPoolLedgerWorkflows() {}

    public static RegionalPoolLedgerService newRegionalPoolLedgerService(RegionalPoolLedgerStore store, Clock clock, Registry flags) {
        return new RegionalPoolLedgerService(
                store,
                RegionalPoolLedgerRules.defaultRegionalPoolLedgerValidator(),
                clock,
                new ArrayList<>(),
                RegionalPoolLedgerEngines.defaultRegionalPoolLedgerEngine(flags));
    }
}
