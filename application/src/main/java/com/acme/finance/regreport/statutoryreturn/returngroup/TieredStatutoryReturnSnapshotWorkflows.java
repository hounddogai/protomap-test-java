package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredStatutoryReturnSnapshotWorkflows {
    private TieredStatutoryReturnSnapshotWorkflows() {}

    public static TieredStatutoryReturnSnapshotDesk newTieredStatutoryReturnSnapshotDesk(TieredStatutoryReturnSnapshotStore store, Clock clock, Registry flags) {
        return new TieredStatutoryReturnSnapshotDesk(
                store,
                TieredStatutoryReturnSnapshotRules.defaultTieredStatutoryReturnSnapshotValidator(),
                clock,
                new ArrayList<>(),
                TieredStatutoryReturnSnapshotEngines.defaultTieredStatutoryReturnSnapshotEngine(flags));
    }
}
