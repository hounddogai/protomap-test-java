package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictDriverLedgerWorkflows {
    private StrictDriverLedgerWorkflows() {}

    public static StrictDriverLedgerWorkflow newStrictDriverLedgerWorkflow(StrictDriverLedgerStore store, Clock clock) {
        return new StrictDriverLedgerWorkflow(
                store,
                StrictDriverLedgerRules.defaultStrictDriverLedgerValidator(),
                clock,
                new ArrayList<>(),
                StrictDriverLedgerEngines.defaultStrictDriverLedgerEngine());
    }
}
