package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FilingBatchWorkflows {
    private FilingBatchWorkflows() {}

    public static FilingBatchManager newFilingBatchManager(FilingBatchStore store, Clock clock, Registry flags) {
        return new FilingBatchManager(
                store,
                FilingBatchRules.defaultFilingBatchValidator(),
                clock,
                new ArrayList<>(),
                FilingBatchEngines.defaultFilingBatchEngine(flags));
    }
}
