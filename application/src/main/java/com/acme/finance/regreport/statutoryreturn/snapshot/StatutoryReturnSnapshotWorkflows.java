package com.acme.finance.regreport.statutoryreturn.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnSnapshotWorkflows {
    private StatutoryReturnSnapshotWorkflows() {}

    public static StatutoryReturnSnapshotDesk newStatutoryReturnSnapshotDesk(StatutoryReturnSnapshotStore store, Clock clock) {
        return new StatutoryReturnSnapshotDesk(
                store,
                StatutoryReturnSnapshotRules.defaultStatutoryReturnSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
