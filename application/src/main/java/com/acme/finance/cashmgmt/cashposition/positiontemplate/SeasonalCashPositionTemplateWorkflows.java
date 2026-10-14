package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalCashPositionTemplateWorkflows {
    private SeasonalCashPositionTemplateWorkflows() {}

    public static SeasonalCashPositionTemplateManager newSeasonalCashPositionTemplateManager(SeasonalCashPositionTemplateStore store, Clock clock) {
        return new SeasonalCashPositionTemplateManager(
                store,
                SeasonalCashPositionTemplateRules.defaultSeasonalCashPositionTemplateValidator(),
                clock,
                new ArrayList<>());
    }
}
