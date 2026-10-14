package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalCapitalCallTemplateWorkflows {
    private SeasonalCapitalCallTemplateWorkflows() {}

    public static SeasonalCapitalCallTemplateCoordinator newSeasonalCapitalCallTemplateCoordinator(SeasonalCapitalCallTemplateStore store, Clock clock) {
        return new SeasonalCapitalCallTemplateCoordinator(
                store,
                SeasonalCapitalCallTemplateRules.defaultSeasonalCapitalCallTemplateValidator(),
                clock,
                new ArrayList<>());
    }
}
