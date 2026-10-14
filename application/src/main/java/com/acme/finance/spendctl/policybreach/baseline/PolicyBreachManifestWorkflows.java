package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PolicyBreachManifestWorkflows {
    private PolicyBreachManifestWorkflows() {}

    public static PolicyBreachManifestDesk newPolicyBreachManifestDesk(PolicyBreachManifestStore store, Clock clock, Registry flags) {
        return new PolicyBreachManifestDesk(
                store,
                PolicyBreachManifestRules.defaultPolicyBreachManifestValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachManifestEngines.defaultPolicyBreachManifestEngine(flags));
    }
}
