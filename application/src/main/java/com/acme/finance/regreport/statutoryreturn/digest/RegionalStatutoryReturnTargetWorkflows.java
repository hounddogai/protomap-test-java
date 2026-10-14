package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalStatutoryReturnTargetWorkflows {
    private RegionalStatutoryReturnTargetWorkflows() {}

    public static RegionalStatutoryReturnTargetWorkflow newRegionalStatutoryReturnTargetWorkflow(RegionalStatutoryReturnTargetStore store, Clock clock, Registry flags) {
        return new RegionalStatutoryReturnTargetWorkflow(
                store,
                RegionalStatutoryReturnTargetRules.defaultRegionalStatutoryReturnTargetValidator(),
                clock,
                new ArrayList<>(),
                RegionalStatutoryReturnTargetEngines.defaultRegionalStatutoryReturnTargetEngine(flags));
    }
}
