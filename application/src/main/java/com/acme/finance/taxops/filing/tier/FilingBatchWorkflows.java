package com.acme.finance.taxops.filing.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FilingBatchWorkflows {
    private FilingBatchWorkflows() {}

    public static FilingBatchDesk newFilingBatchDesk(FilingBatchStore store, Clock clock, Registry flags) {
        return new FilingBatchDesk(
                store,
                FilingBatchRules.defaultFilingBatchValidator(),
                clock,
                new ArrayList<>(),
                FilingBatchEngines.defaultFilingBatchEngine(flags));
    }
}
