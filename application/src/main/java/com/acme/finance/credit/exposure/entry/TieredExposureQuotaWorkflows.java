package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredExposureQuotaWorkflows {
    private TieredExposureQuotaWorkflows() {}

    public static TieredExposureQuotaWorkflow newTieredExposureQuotaWorkflow(TieredExposureQuotaStore store, Clock clock, Registry flags) {
        return new TieredExposureQuotaWorkflow(
                store,
                TieredExposureQuotaRules.defaultTieredExposureQuotaValidator(),
                clock,
                new ArrayList<>(),
                TieredExposureQuotaEngines.defaultTieredExposureQuotaEngine(flags));
    }
}
