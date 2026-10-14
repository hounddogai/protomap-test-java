package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredStatutoryReturnAllocationWorkflows {
    private TieredStatutoryReturnAllocationWorkflows() {}

    public static TieredStatutoryReturnAllocationDesk newTieredStatutoryReturnAllocationDesk(TieredStatutoryReturnAllocationStore store, Clock clock, Registry flags) {
        return new TieredStatutoryReturnAllocationDesk(
                store,
                TieredStatutoryReturnAllocationRules.defaultTieredStatutoryReturnAllocationValidator(),
                clock,
                new ArrayList<>(),
                TieredStatutoryReturnAllocationEngines.defaultTieredStatutoryReturnAllocationEngine(flags));
    }
}
