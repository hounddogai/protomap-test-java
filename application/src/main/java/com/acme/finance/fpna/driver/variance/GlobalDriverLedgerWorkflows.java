package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalDriverLedgerWorkflows {
    private GlobalDriverLedgerWorkflows() {}

    public static GlobalDriverLedgerService newGlobalDriverLedgerService(GlobalDriverLedgerStore store, Clock clock) {
        return new GlobalDriverLedgerService(
                store,
                GlobalDriverLedgerRules.defaultGlobalDriverLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
