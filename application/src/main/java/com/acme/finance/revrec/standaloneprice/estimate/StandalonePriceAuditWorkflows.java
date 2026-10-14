package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StandalonePriceAuditWorkflows {
    private StandalonePriceAuditWorkflows() {}

    public static StandalonePriceAuditManager newStandalonePriceAuditManager(StandalonePriceAuditStore store, Clock clock, Registry flags) {
        return new StandalonePriceAuditManager(
                store,
                StandalonePriceAuditRules.defaultStandalonePriceAuditValidator(),
                clock,
                new ArrayList<>(),
                StandalonePriceAuditEngines.defaultStandalonePriceAuditEngine(flags));
    }
}
