package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RenewalTemplateWorkflows {
    private RenewalTemplateWorkflows() {}

    public static RenewalTemplateWorkflow newRenewalTemplateWorkflow(RenewalTemplateStore store, Clock clock) {
        return new RenewalTemplateWorkflow(
                store,
                RenewalTemplateRules.defaultRenewalTemplateValidator(),
                clock,
                new ArrayList<>());
    }
}
