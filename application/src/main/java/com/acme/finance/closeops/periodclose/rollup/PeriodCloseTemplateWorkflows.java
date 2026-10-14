package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PeriodCloseTemplateWorkflows {
    private PeriodCloseTemplateWorkflows() {}

    public static PeriodCloseTemplateDesk newPeriodCloseTemplateDesk(PeriodCloseTemplateStore store, Clock clock) {
        return new PeriodCloseTemplateDesk(
                store,
                PeriodCloseTemplateRules.defaultPeriodCloseTemplateValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseTemplateEngines.defaultPeriodCloseTemplateEngine());
    }
}
