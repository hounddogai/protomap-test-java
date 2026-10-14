package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundScoreWorkflows {
    private FundScoreWorkflows() {}

    public static FundScoreService newFundScoreService(FundScoreStore store, Clock clock) {
        return new FundScoreService(
                store,
                FundScoreRules.defaultFundScoreValidator(),
                clock,
                new ArrayList<>(),
                FundScoreEngines.defaultFundScoreEngine());
    }
}
