package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PolicyBreachAdjustmentWorkflows {
    private PolicyBreachAdjustmentWorkflows() {}

    public static PolicyBreachAdjustmentDesk newPolicyBreachAdjustmentDesk(PolicyBreachAdjustmentStore store, Clock clock, Registry flags) {
        return new PolicyBreachAdjustmentDesk(
                store,
                PolicyBreachAdjustmentRules.defaultPolicyBreachAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachAdjustmentEngines.defaultPolicyBreachAdjustmentEngine(flags));
    }
}
