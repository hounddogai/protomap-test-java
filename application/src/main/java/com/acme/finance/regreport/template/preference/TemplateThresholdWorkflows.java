package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TemplateThresholdWorkflows {
    private TemplateThresholdWorkflows() {}

    public static TemplateThresholdDesk newTemplateThresholdDesk(TemplateThresholdStore store, Clock clock, Registry flags) {
        return new TemplateThresholdDesk(
                store,
                TemplateThresholdRules.defaultTemplateThresholdValidator(),
                clock,
                new ArrayList<>(),
                TemplateThresholdEngines.defaultTemplateThresholdEngine(flags));
    }
}
