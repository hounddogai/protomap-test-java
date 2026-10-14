package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TemplateAllocationWorkflows {
    private TemplateAllocationWorkflows() {}

    public static TemplateAllocationManager newTemplateAllocationManager(TemplateAllocationStore store, Clock clock, Registry flags) {
        return new TemplateAllocationManager(
                store,
                TemplateAllocationRules.defaultTemplateAllocationValidator(),
                clock,
                new ArrayList<>(),
                TemplateAllocationEngines.defaultTemplateAllocationEngine(flags));
    }
}
