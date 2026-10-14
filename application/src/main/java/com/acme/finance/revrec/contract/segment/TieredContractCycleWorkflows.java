package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredContractCycleWorkflows {
    private TieredContractCycleWorkflows() {}

    public static TieredContractCycleDesk newTieredContractCycleDesk(TieredContractCycleStore store, Clock clock) {
        return new TieredContractCycleDesk(
                store,
                TieredContractCycleRules.defaultTieredContractCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
