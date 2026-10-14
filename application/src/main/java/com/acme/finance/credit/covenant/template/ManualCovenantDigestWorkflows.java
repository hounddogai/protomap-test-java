package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualCovenantDigestWorkflows {
    private ManualCovenantDigestWorkflows() {}

    public static ManualCovenantDigestCoordinator newManualCovenantDigestCoordinator(ManualCovenantDigestStore store, Clock clock) {
        return new ManualCovenantDigestCoordinator(
                store,
                ManualCovenantDigestRules.defaultManualCovenantDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
