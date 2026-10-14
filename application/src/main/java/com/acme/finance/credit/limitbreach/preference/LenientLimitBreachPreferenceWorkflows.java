package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientLimitBreachPreferenceWorkflows {
    private LenientLimitBreachPreferenceWorkflows() {}

    public static LenientLimitBreachPreferenceManager newLenientLimitBreachPreferenceManager(LenientLimitBreachPreferenceStore store, Clock clock) {
        return new LenientLimitBreachPreferenceManager(
                store,
                LenientLimitBreachPreferenceRules.defaultLenientLimitBreachPreferenceValidator(),
                clock,
                new ArrayList<>(),
                LenientLimitBreachPreferenceEngines.defaultLenientLimitBreachPreferenceEngine());
    }
}
