package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultSubmissionRollupWorkflows {
    private DefaultSubmissionRollupWorkflows() {}

    public static DefaultSubmissionRollupWorkflow newDefaultSubmissionRollupWorkflow(DefaultSubmissionRollupStore store, Clock clock) {
        return new DefaultSubmissionRollupWorkflow(
                store,
                DefaultSubmissionRollupRules.defaultDefaultSubmissionRollupValidator(),
                clock,
                new ArrayList<>(),
                DefaultSubmissionRollupEngines.defaultDefaultSubmissionRollupEngine());
    }
}
