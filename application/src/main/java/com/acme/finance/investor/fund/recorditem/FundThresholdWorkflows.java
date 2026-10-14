package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundThresholdWorkflows {
    private FundThresholdWorkflows() {}

    public static FundThresholdWorkflow newFundThresholdWorkflow(FundThresholdStore store, Clock clock) {
        return new FundThresholdWorkflow(
                store,
                FundThresholdRules.defaultFundThresholdValidator(),
                clock,
                new ArrayList<>(),
                FundThresholdEngines.defaultFundThresholdEngine());
    }
}
