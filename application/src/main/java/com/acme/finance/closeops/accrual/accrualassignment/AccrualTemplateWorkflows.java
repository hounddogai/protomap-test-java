package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualTemplateWorkflows {
    private AccrualTemplateWorkflows() {}

    public static AccrualTemplateCoordinator newAccrualTemplateCoordinator(AccrualTemplateStore store, Clock clock) {
        return new AccrualTemplateCoordinator(
                store,
                AccrualTemplateRules.defaultAccrualTemplateValidator(),
                clock,
                new ArrayList<>(),
                AccrualTemplateEngines.defaultAccrualTemplateEngine());
    }
}
