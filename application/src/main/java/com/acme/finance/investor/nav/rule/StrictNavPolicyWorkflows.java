package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictNavPolicyWorkflows {
    private StrictNavPolicyWorkflows() {}

    public static StrictNavPolicyCoordinator newStrictNavPolicyCoordinator(StrictNavPolicyStore store, Clock clock) {
        return new StrictNavPolicyCoordinator(
                store,
                StrictNavPolicyRules.defaultStrictNavPolicyValidator(),
                clock,
                new ArrayList<>());
    }
}
