package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionTemplateWorkflows {
    private CashPositionTemplateWorkflows() {}

    public static CashPositionTemplateDesk newCashPositionTemplateDesk(CashPositionTemplateStore store, Clock clock) {
        return new CashPositionTemplateDesk(
                store,
                CashPositionTemplateRules.defaultCashPositionTemplateValidator(),
                clock,
                new ArrayList<>(),
                CashPositionTemplateEngines.defaultCashPositionTemplateEngine());
    }
}
