package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredAllocationRollupWorkflows {
    private TieredAllocationRollupWorkflows() {}

    public static TieredAllocationRollupDesk newTieredAllocationRollupDesk(TieredAllocationRollupStore store, Clock clock, Registry flags) {
        return new TieredAllocationRollupDesk(
                store,
                TieredAllocationRollupRules.defaultTieredAllocationRollupValidator(),
                clock,
                new ArrayList<>(),
                TieredAllocationRollupEngines.defaultTieredAllocationRollupEngine(flags));
    }
}
