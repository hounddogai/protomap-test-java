package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BillingTemplateWorkflows {
    private BillingTemplateWorkflows() {}

    public static BillingTemplateWorkflow newBillingTemplateWorkflow(BillingTemplateStore store, Clock clock, Registry flags) {
        return new BillingTemplateWorkflow(
                store,
                BillingTemplateRules.defaultBillingTemplateValidator(),
                clock,
                new ArrayList<>(),
                BillingTemplateEngines.defaultBillingTemplateEngine(flags));
    }
}
