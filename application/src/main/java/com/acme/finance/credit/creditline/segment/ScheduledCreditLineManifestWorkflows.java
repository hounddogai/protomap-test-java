package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledCreditLineManifestWorkflows {
    private ScheduledCreditLineManifestWorkflows() {}

    public static ScheduledCreditLineManifestCoordinator newScheduledCreditLineManifestCoordinator(ScheduledCreditLineManifestStore store, Clock clock, Registry flags) {
        return new ScheduledCreditLineManifestCoordinator(
                store,
                ScheduledCreditLineManifestRules.defaultScheduledCreditLineManifestValidator(),
                clock,
                new ArrayList<>(),
                ScheduledCreditLineManifestEngines.defaultScheduledCreditLineManifestEngine(flags));
    }
}
