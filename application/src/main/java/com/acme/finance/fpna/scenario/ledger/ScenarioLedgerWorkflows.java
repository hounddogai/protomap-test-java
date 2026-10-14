package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScenarioLedgerWorkflows {
    private ScenarioLedgerWorkflows() {}

    public static ScenarioLedgerDesk newScenarioLedgerDesk(ScenarioLedgerStore store, Clock clock) {
        return new ScenarioLedgerDesk(
                store,
                ScenarioLedgerRules.defaultScenarioLedgerValidator(),
                clock,
                new ArrayList<>(),
                ScenarioLedgerEngines.defaultScenarioLedgerEngine());
    }
}
