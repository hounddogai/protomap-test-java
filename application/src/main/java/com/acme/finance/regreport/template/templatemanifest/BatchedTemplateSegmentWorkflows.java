package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedTemplateSegmentWorkflows {
    private BatchedTemplateSegmentWorkflows() {}

    public static BatchedTemplateSegmentCoordinator newBatchedTemplateSegmentCoordinator(BatchedTemplateSegmentStore store, Clock clock, Registry flags) {
        return new BatchedTemplateSegmentCoordinator(
                store,
                BatchedTemplateSegmentRules.defaultBatchedTemplateSegmentValidator(),
                clock,
                new ArrayList<>(),
                BatchedTemplateSegmentEngines.defaultBatchedTemplateSegmentEngine(flags));
    }
}
