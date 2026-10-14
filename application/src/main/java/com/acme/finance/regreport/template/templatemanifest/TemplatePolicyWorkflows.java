package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplatePolicyWorkflows {
    private TemplatePolicyWorkflows() {}

    public static TemplatePolicyService newTemplatePolicyService(TemplatePolicyStore store, Clock clock) {
        return new TemplatePolicyService(
                store,
                TemplatePolicyRules.defaultTemplatePolicyValidator(),
                clock,
                new ArrayList<>(),
                TemplatePolicyEngines.defaultTemplatePolicyEngine());
    }
}
