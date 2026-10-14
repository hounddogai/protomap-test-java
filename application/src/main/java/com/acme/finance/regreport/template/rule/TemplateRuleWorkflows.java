package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TemplateRuleWorkflows {
    private TemplateRuleWorkflows() {}

    public static TemplateRuleDesk newTemplateRuleDesk(TemplateRuleStore store, Clock clock, Registry flags) {
        return new TemplateRuleDesk(
                store,
                TemplateRuleRules.defaultTemplateRuleValidator(),
                clock,
                new ArrayList<>(),
                TemplateRuleEngines.defaultTemplateRuleEngine(flags));
    }
}
