package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PeriodCloseProfileWorkflows {
    private PeriodCloseProfileWorkflows() {}

    public static PeriodCloseProfileService newPeriodCloseProfileService(PeriodCloseProfileStore store, Clock clock) {
        return new PeriodCloseProfileService(
                store,
                PeriodCloseProfileRules.defaultPeriodCloseProfileValidator(),
                clock,
                new ArrayList<>());
    }
}
