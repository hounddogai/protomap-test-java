package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DistributionRecordWorkflows {
    private DistributionRecordWorkflows() {}

    public static DistributionRecordWorkflow newDistributionRecordWorkflow(DistributionRecordStore store, Clock clock, Registry flags) {
        return new DistributionRecordWorkflow(
                store,
                DistributionRecordRules.defaultDistributionRecordValidator(),
                clock,
                new ArrayList<>(),
                DistributionRecordEngines.defaultDistributionRecordEngine(flags));
    }
}
