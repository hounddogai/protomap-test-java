package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualScoreWorkflows {
    private AccrualScoreWorkflows() {}

    public static AccrualScoreDesk newAccrualScoreDesk(AccrualScoreStore store, Clock clock) {
        return new AccrualScoreDesk(
                store,
                AccrualScoreRules.defaultAccrualScoreValidator(),
                clock,
                new ArrayList<>(),
                AccrualScoreEngines.defaultAccrualScoreEngine());
    }
}
