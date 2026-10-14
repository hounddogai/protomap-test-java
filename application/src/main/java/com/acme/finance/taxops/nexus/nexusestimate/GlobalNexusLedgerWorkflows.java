package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalNexusLedgerWorkflows {
    private GlobalNexusLedgerWorkflows() {}

    public static GlobalNexusLedgerService newGlobalNexusLedgerService(GlobalNexusLedgerStore store, Clock clock) {
        return new GlobalNexusLedgerService(
                store,
                GlobalNexusLedgerRules.defaultGlobalNexusLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
