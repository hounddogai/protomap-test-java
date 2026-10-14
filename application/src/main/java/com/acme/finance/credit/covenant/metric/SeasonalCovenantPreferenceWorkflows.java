package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalCovenantPreferenceWorkflows {
    private SeasonalCovenantPreferenceWorkflows() {}

    public static SeasonalCovenantPreferenceManager newSeasonalCovenantPreferenceManager(SeasonalCovenantPreferenceStore store, Clock clock, Registry flags) {
        return new SeasonalCovenantPreferenceManager(
                store,
                SeasonalCovenantPreferenceRules.defaultSeasonalCovenantPreferenceValidator(),
                clock,
                new ArrayList<>(),
                SeasonalCovenantPreferenceEngines.defaultSeasonalCovenantPreferenceEngine(flags));
    }
}
