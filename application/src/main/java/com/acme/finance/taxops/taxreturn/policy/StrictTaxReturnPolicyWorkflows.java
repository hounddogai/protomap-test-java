package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictTaxReturnPolicyWorkflows {
    private StrictTaxReturnPolicyWorkflows() {}

    public static StrictTaxReturnPolicyCoordinator newStrictTaxReturnPolicyCoordinator(StrictTaxReturnPolicyStore store, Clock clock) {
        return new StrictTaxReturnPolicyCoordinator(
                store,
                StrictTaxReturnPolicyRules.defaultStrictTaxReturnPolicyValidator(),
                clock,
                new ArrayList<>());
    }
}
