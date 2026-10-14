package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StandalonePriceSnapshotWorkflows {
    private StandalonePriceSnapshotWorkflows() {}

    public static StandalonePriceSnapshotService newStandalonePriceSnapshotService(StandalonePriceSnapshotStore store, Clock clock) {
        return new StandalonePriceSnapshotService(
                store,
                StandalonePriceSnapshotRules.defaultStandalonePriceSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
