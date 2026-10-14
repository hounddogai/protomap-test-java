package com.acme.finance.regreport.template.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TemplateTargetWorkflows {
    private TemplateTargetWorkflows() {}

    public static TemplateTargetService newTemplateTargetService(TemplateTargetStore store, Clock clock, Registry flags) {
        return new TemplateTargetService(
                store,
                TemplateTargetRules.defaultTemplateTargetValidator(),
                clock,
                new ArrayList<>(),
                TemplateTargetEngines.defaultTemplateTargetEngine(flags));
    }
}
