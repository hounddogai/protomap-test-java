package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplateTierWorkflows {
    private TemplateTierWorkflows() {}

    public static TemplateTierService newTemplateTierService(TemplateTierStore store, Clock clock) {
        return new TemplateTierService(
                store,
                TemplateTierRules.defaultTemplateTierValidator(),
                clock,
                new ArrayList<>());
    }
}
