package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingCreditLineBatchWorkflows {
    private RollingCreditLineBatchWorkflows() {}

    public static RollingCreditLineBatchManager newRollingCreditLineBatchManager(RollingCreditLineBatchStore store, Clock clock) {
        return new RollingCreditLineBatchManager(
                store,
                RollingCreditLineBatchRules.defaultRollingCreditLineBatchValidator(),
                clock,
                new ArrayList<>());
    }
}
