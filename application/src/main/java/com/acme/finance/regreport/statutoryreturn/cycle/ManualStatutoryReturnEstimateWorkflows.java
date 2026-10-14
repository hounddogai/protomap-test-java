package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualStatutoryReturnEstimateWorkflows {
    private ManualStatutoryReturnEstimateWorkflows() {}

    public static ManualStatutoryReturnEstimateDesk newManualStatutoryReturnEstimateDesk(ManualStatutoryReturnEstimateStore store, Clock clock) {
        return new ManualStatutoryReturnEstimateDesk(
                store,
                ManualStatutoryReturnEstimateRules.defaultManualStatutoryReturnEstimateValidator(),
                clock,
                new ArrayList<>(),
                ManualStatutoryReturnEstimateEngines.defaultManualStatutoryReturnEstimateEngine());
    }
}
