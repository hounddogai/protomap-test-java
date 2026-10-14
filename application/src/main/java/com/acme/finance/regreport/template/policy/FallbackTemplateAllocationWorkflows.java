package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackTemplateAllocationWorkflows {
    private FallbackTemplateAllocationWorkflows() {}

    public static FallbackTemplateAllocationWorkflow newFallbackTemplateAllocationWorkflow(FallbackTemplateAllocationStore store, Clock clock, Registry flags) {
        return new FallbackTemplateAllocationWorkflow(
                store,
                FallbackTemplateAllocationRules.defaultFallbackTemplateAllocationValidator(),
                clock,
                new ArrayList<>(),
                FallbackTemplateAllocationEngines.defaultFallbackTemplateAllocationEngine(flags));
    }
}
