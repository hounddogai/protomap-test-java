package com.acme.finance.closeops.periodclose.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PeriodCloseEstimateWorkflows {
    private PeriodCloseEstimateWorkflows() {}

    public static PeriodCloseEstimateService newPeriodCloseEstimateService(PeriodCloseEstimateStore store, Clock clock, Registry flags) {
        return new PeriodCloseEstimateService(
                store,
                PeriodCloseEstimateRules.defaultPeriodCloseEstimateValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseEstimateEngines.defaultPeriodCloseEstimateEngine(flags));
    }
}
