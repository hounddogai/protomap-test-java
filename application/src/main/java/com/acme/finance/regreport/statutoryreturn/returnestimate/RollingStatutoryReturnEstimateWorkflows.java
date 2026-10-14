package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingStatutoryReturnEstimateWorkflows {
    private RollingStatutoryReturnEstimateWorkflows() {}

    public static RollingStatutoryReturnEstimateService newRollingStatutoryReturnEstimateService(RollingStatutoryReturnEstimateStore store, Clock clock, Registry flags) {
        return new RollingStatutoryReturnEstimateService(
                store,
                RollingStatutoryReturnEstimateRules.defaultRollingStatutoryReturnEstimateValidator(),
                clock,
                new ArrayList<>(),
                RollingStatutoryReturnEstimateEngines.defaultRollingStatutoryReturnEstimateEngine(flags));
    }
}
