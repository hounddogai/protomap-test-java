package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalLimitBreachSegmentWorkflows {
    private SeasonalLimitBreachSegmentWorkflows() {}

    public static SeasonalLimitBreachSegmentDesk newSeasonalLimitBreachSegmentDesk(SeasonalLimitBreachSegmentStore store, Clock clock) {
        return new SeasonalLimitBreachSegmentDesk(
                store,
                SeasonalLimitBreachSegmentRules.defaultSeasonalLimitBreachSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
