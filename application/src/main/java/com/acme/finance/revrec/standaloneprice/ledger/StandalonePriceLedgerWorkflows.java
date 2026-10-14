package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StandalonePriceLedgerWorkflows {
    private StandalonePriceLedgerWorkflows() {}

    public static StandalonePriceLedgerService newStandalonePriceLedgerService(StandalonePriceLedgerStore store, Clock clock) {
        return new StandalonePriceLedgerService(
                store,
                StandalonePriceLedgerRules.defaultStandalonePriceLedgerValidator(),
                clock,
                new ArrayList<>(),
                StandalonePriceLedgerEngines.defaultStandalonePriceLedgerEngine());
    }
}
