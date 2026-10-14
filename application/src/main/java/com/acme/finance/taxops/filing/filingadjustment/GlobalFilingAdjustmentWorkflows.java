package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalFilingAdjustmentWorkflows {
    private GlobalFilingAdjustmentWorkflows() {}

    public static GlobalFilingAdjustmentService newGlobalFilingAdjustmentService(GlobalFilingAdjustmentStore store, Clock clock) {
        return new GlobalFilingAdjustmentService(
                store,
                GlobalFilingAdjustmentRules.defaultGlobalFilingAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
