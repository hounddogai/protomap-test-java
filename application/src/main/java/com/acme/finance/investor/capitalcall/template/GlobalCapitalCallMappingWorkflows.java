package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalCapitalCallMappingWorkflows {
    private GlobalCapitalCallMappingWorkflows() {}

    public static GlobalCapitalCallMappingService newGlobalCapitalCallMappingService(GlobalCapitalCallMappingStore store, Clock clock) {
        return new GlobalCapitalCallMappingService(
                store,
                GlobalCapitalCallMappingRules.defaultGlobalCapitalCallMappingValidator(),
                clock,
                new ArrayList<>());
    }
}
