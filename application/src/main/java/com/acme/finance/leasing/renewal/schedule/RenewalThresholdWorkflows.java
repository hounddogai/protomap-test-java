package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RenewalThresholdWorkflows {
    private RenewalThresholdWorkflows() {}

    public static RenewalThresholdManager newRenewalThresholdManager(RenewalThresholdStore store, Clock clock, Registry flags) {
        return new RenewalThresholdManager(
                store,
                RenewalThresholdRules.defaultRenewalThresholdValidator(),
                clock,
                new ArrayList<>(),
                RenewalThresholdEngines.defaultRenewalThresholdEngine(flags));
    }
}
