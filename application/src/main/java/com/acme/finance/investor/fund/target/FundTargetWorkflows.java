package com.acme.finance.investor.fund.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundTargetWorkflows {
    private FundTargetWorkflows() {}

    public static FundTargetManager newFundTargetManager(FundTargetStore store, Clock clock) {
        return new FundTargetManager(
                store,
                FundTargetRules.defaultFundTargetValidator(),
                clock,
                new ArrayList<>(),
                FundTargetEngines.defaultFundTargetEngine());
    }
}
