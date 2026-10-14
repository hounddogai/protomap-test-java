package com.acme.finance.regreport.validation.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictValidationScoreWorkflows {
    private StrictValidationScoreWorkflows() {}

    public static StrictValidationScoreManager newStrictValidationScoreManager(StrictValidationScoreStore store, Clock clock) {
        return new StrictValidationScoreManager(
                store,
                StrictValidationScoreRules.defaultStrictValidationScoreValidator(),
                clock,
                new ArrayList<>());
    }
}
