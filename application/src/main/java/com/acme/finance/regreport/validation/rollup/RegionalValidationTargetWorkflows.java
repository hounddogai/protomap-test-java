package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalValidationTargetWorkflows {
    private RegionalValidationTargetWorkflows() {}

    public static RegionalValidationTargetManager newRegionalValidationTargetManager(RegionalValidationTargetStore store, Clock clock, Registry flags) {
        return new RegionalValidationTargetManager(
                store,
                RegionalValidationTargetRules.defaultRegionalValidationTargetValidator(),
                clock,
                new ArrayList<>(),
                RegionalValidationTargetEngines.defaultRegionalValidationTargetEngine(flags));
    }
}
