package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundSummaryWorkflows {
    private FundSummaryWorkflows() {}

    public static FundSummaryCoordinator newFundSummaryCoordinator(FundSummaryStore store, Clock clock) {
        return new FundSummaryCoordinator(
                store,
                FundSummaryRules.defaultFundSummaryValidator(),
                clock,
                new ArrayList<>());
    }
}
