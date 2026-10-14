package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RenewalBatchWorkflows {
    private RenewalBatchWorkflows() {}

    public static RenewalBatchDesk newRenewalBatchDesk(RenewalBatchStore store, Clock clock) {
        return new RenewalBatchDesk(
                store,
                RenewalBatchRules.defaultRenewalBatchValidator(),
                clock,
                new ArrayList<>(),
                RenewalBatchEngines.defaultRenewalBatchEngine());
    }
}
