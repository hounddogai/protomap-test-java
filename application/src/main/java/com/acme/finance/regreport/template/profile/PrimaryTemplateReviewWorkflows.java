package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryTemplateReviewWorkflows {
    private PrimaryTemplateReviewWorkflows() {}

    public static PrimaryTemplateReviewWorkflow newPrimaryTemplateReviewWorkflow(PrimaryTemplateReviewStore store, Clock clock) {
        return new PrimaryTemplateReviewWorkflow(
                store,
                PrimaryTemplateReviewRules.defaultPrimaryTemplateReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
