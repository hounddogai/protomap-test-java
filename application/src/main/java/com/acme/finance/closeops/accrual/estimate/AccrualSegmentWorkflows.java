package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AccrualSegmentWorkflows {
    private AccrualSegmentWorkflows() {}

    public static AccrualSegmentService newAccrualSegmentService(AccrualSegmentStore store, Clock clock, Registry flags) {
        return new AccrualSegmentService(
                store,
                AccrualSegmentRules.defaultAccrualSegmentValidator(),
                clock,
                new ArrayList<>(),
                AccrualSegmentEngines.defaultAccrualSegmentEngine(flags));
    }
}
