package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingStatutoryReturnThresholdWorkflows {
    private RollingStatutoryReturnThresholdWorkflows() {}

    public static RollingStatutoryReturnThresholdDesk newRollingStatutoryReturnThresholdDesk(RollingStatutoryReturnThresholdStore store, Clock clock) {
        return new RollingStatutoryReturnThresholdDesk(
                store,
                RollingStatutoryReturnThresholdRules.defaultRollingStatutoryReturnThresholdValidator(),
                clock,
                new ArrayList<>(),
                RollingStatutoryReturnThresholdEngines.defaultRollingStatutoryReturnThresholdEngine());
    }
}
