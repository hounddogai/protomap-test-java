package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplateEntryWorkflows {
    private TemplateEntryWorkflows() {}

    public static TemplateEntryDesk newTemplateEntryDesk(TemplateEntryStore store, Clock clock) {
        return new TemplateEntryDesk(
                store,
                TemplateEntryRules.defaultTemplateEntryValidator(),
                clock,
                new ArrayList<>(),
                TemplateEntryEngines.defaultTemplateEntryEngine());
    }
}
