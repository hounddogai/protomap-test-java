package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedPolicyBreachAdjustmentWorkflows {
    private CappedPolicyBreachAdjustmentWorkflows() {}

    public static CappedPolicyBreachAdjustmentDesk newCappedPolicyBreachAdjustmentDesk(CappedPolicyBreachAdjustmentStore store, Clock clock) {
        return new CappedPolicyBreachAdjustmentDesk(
                store,
                CappedPolicyBreachAdjustmentRules.defaultCappedPolicyBreachAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
