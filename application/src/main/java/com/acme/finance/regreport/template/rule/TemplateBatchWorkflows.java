package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplateBatchWorkflows {
    private TemplateBatchWorkflows() {}

    public static TemplateBatchWorkflow newTemplateBatchWorkflow(TemplateBatchStore store, Clock clock) {
        return new TemplateBatchWorkflow(
                store,
                TemplateBatchRules.defaultTemplateBatchValidator(),
                clock,
                new ArrayList<>());
    }
}
