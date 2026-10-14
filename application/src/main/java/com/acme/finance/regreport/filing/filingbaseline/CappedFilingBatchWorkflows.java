package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedFilingBatchWorkflows {
    private CappedFilingBatchWorkflows() {}

    public static CappedFilingBatchManager newCappedFilingBatchManager(CappedFilingBatchStore store, Clock clock, Registry flags) {
        return new CappedFilingBatchManager(
                store,
                CappedFilingBatchRules.defaultCappedFilingBatchValidator(),
                clock,
                new ArrayList<>(),
                CappedFilingBatchEngines.defaultCappedFilingBatchEngine(flags));
    }
}
