package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingTemplateOverrideWorkflows {
    private PendingTemplateOverrideWorkflows() {}

    public static PendingTemplateOverrideWorkflow newPendingTemplateOverrideWorkflow(PendingTemplateOverrideStore store, Clock clock) {
        return new PendingTemplateOverrideWorkflow(
                store,
                PendingTemplateOverrideRules.defaultPendingTemplateOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
