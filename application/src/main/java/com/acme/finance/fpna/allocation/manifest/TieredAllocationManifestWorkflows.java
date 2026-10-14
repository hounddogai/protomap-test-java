package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredAllocationManifestWorkflows {
    private TieredAllocationManifestWorkflows() {}

    public static TieredAllocationManifestDesk newTieredAllocationManifestDesk(TieredAllocationManifestStore store, Clock clock) {
        return new TieredAllocationManifestDesk(
                store,
                TieredAllocationManifestRules.defaultTieredAllocationManifestValidator(),
                clock,
                new ArrayList<>(),
                TieredAllocationManifestEngines.defaultTieredAllocationManifestEngine());
    }
}
