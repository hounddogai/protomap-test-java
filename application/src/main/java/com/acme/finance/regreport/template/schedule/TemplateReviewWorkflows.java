package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TemplateReviewWorkflows {
    private TemplateReviewWorkflows() {}

    public static TemplateReviewWorkflow newTemplateReviewWorkflow(TemplateReviewStore store, Clock clock, Registry flags) {
        return new TemplateReviewWorkflow(
                store,
                TemplateReviewRules.defaultTemplateReviewValidator(),
                clock,
                new ArrayList<>(),
                TemplateReviewEngines.defaultTemplateReviewEngine(flags));
    }
}
