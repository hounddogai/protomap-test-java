package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StandalonePricePreferenceWorkflows {
    private StandalonePricePreferenceWorkflows() {}

    public static StandalonePricePreferenceDesk newStandalonePricePreferenceDesk(StandalonePricePreferenceStore store, Clock clock) {
        return new StandalonePricePreferenceDesk(
                store,
                StandalonePricePreferenceRules.defaultStandalonePricePreferenceValidator(),
                clock,
                new ArrayList<>(),
                StandalonePricePreferenceEngines.defaultStandalonePricePreferenceEngine());
    }
}
