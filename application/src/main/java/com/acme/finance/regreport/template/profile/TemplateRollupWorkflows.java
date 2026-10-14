package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplateRollupWorkflows {
    private TemplateRollupWorkflows() {}

    public static TemplateRollupService newTemplateRollupService(TemplateRollupStore store, Clock clock) {
        return new TemplateRollupService(
                store,
                TemplateRollupRules.defaultTemplateRollupValidator(),
                clock,
                new ArrayList<>(),
                TemplateRollupEngines.defaultTemplateRollupEngine());
    }
}
