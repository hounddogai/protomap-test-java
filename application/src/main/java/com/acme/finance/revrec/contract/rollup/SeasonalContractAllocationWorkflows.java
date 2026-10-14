package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalContractAllocationWorkflows {
    private SeasonalContractAllocationWorkflows() {}

    public static SeasonalContractAllocationManager newSeasonalContractAllocationManager(SeasonalContractAllocationStore store, Clock clock, Registry flags) {
        return new SeasonalContractAllocationManager(
                store,
                SeasonalContractAllocationRules.defaultSeasonalContractAllocationValidator(),
                clock,
                new ArrayList<>(),
                SeasonalContractAllocationEngines.defaultSeasonalContractAllocationEngine(flags));
    }
}
