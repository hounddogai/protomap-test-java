package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalFilingBatchWorkflows {
    private GlobalFilingBatchWorkflows() {}

    public static GlobalFilingBatchService newGlobalFilingBatchService(GlobalFilingBatchStore store, Clock clock, Registry flags) {
        return new GlobalFilingBatchService(
                store,
                GlobalFilingBatchRules.defaultGlobalFilingBatchValidator(),
                clock,
                new ArrayList<>(),
                GlobalFilingBatchEngines.defaultGlobalFilingBatchEngine(flags));
    }
}
