package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalFilingSnapshotWorkflows {
    private GlobalFilingSnapshotWorkflows() {}

    public static GlobalFilingSnapshotDesk newGlobalFilingSnapshotDesk(GlobalFilingSnapshotStore store, Clock clock, Registry flags) {
        return new GlobalFilingSnapshotDesk(
                store,
                GlobalFilingSnapshotRules.defaultGlobalFilingSnapshotValidator(),
                clock,
                new ArrayList<>(),
                GlobalFilingSnapshotEngines.defaultGlobalFilingSnapshotEngine(flags));
    }
}
