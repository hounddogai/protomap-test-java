package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualCreditLineScoreWorkflows {
    private ManualCreditLineScoreWorkflows() {}

    public static ManualCreditLineScoreManager newManualCreditLineScoreManager(ManualCreditLineScoreStore store, Clock clock) {
        return new ManualCreditLineScoreManager(
                store,
                ManualCreditLineScoreRules.defaultManualCreditLineScoreValidator(),
                clock,
                new ArrayList<>());
    }
}
