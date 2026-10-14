package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalExposureSnapshotWorkflows {
    private RegionalExposureSnapshotWorkflows() {}

    public static RegionalExposureSnapshotService newRegionalExposureSnapshotService(RegionalExposureSnapshotStore store, Clock clock, Registry flags) {
        return new RegionalExposureSnapshotService(
                store,
                RegionalExposureSnapshotRules.defaultRegionalExposureSnapshotValidator(),
                clock,
                new ArrayList<>(),
                RegionalExposureSnapshotEngines.defaultRegionalExposureSnapshotEngine(flags));
    }
}
