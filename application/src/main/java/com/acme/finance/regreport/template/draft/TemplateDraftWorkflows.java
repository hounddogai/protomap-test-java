package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplateDraftWorkflows {
    private TemplateDraftWorkflows() {}

    public static TemplateDraftDesk newTemplateDraftDesk(TemplateDraftStore store, Clock clock) {
        return new TemplateDraftDesk(
                store,
                TemplateDraftRules.defaultTemplateDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
