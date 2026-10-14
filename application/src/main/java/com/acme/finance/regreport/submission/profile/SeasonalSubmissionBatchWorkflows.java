package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalSubmissionBatchWorkflows {
    private SeasonalSubmissionBatchWorkflows() {}

    public static SeasonalSubmissionBatchManager newSeasonalSubmissionBatchManager(SeasonalSubmissionBatchStore store, Clock clock, Registry flags) {
        return new SeasonalSubmissionBatchManager(
                store,
                SeasonalSubmissionBatchRules.defaultSeasonalSubmissionBatchValidator(),
                clock,
                new ArrayList<>(),
                SeasonalSubmissionBatchEngines.defaultSeasonalSubmissionBatchEngine(flags));
    }
}
