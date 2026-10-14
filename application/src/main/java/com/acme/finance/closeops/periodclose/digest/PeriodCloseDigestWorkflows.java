package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PeriodCloseDigestWorkflows {
    private PeriodCloseDigestWorkflows() {}

    public static PeriodCloseDigestCoordinator newPeriodCloseDigestCoordinator(PeriodCloseDigestStore store, Clock clock) {
        return new PeriodCloseDigestCoordinator(
                store,
                PeriodCloseDigestRules.defaultPeriodCloseDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
