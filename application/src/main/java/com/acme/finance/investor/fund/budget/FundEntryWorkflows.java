package com.acme.finance.investor.fund.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundEntryWorkflows {
    private FundEntryWorkflows() {}

    public static FundEntryCoordinator newFundEntryCoordinator(FundEntryStore store, Clock clock) {
        return new FundEntryCoordinator(
                store,
                FundEntryRules.defaultFundEntryValidator(),
                clock,
                new ArrayList<>(),
                FundEntryEngines.defaultFundEntryEngine());
    }
}
