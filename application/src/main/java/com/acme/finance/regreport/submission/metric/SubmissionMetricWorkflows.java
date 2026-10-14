package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SubmissionMetricWorkflows {
    private SubmissionMetricWorkflows() {}

    public static SubmissionMetricDesk newSubmissionMetricDesk(SubmissionMetricStore store, Clock clock, Registry flags) {
        return new SubmissionMetricDesk(
                store,
                SubmissionMetricRules.defaultSubmissionMetricValidator(),
                clock,
                new ArrayList<>(),
                SubmissionMetricEngines.defaultSubmissionMetricEngine(flags));
    }
}
