package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundTierWorkflows {
    private FundTierWorkflows() {}

    public static FundTierDesk newFundTierDesk(FundTierStore store, Clock clock) {
        return new FundTierDesk(store, FundTierRules.defaultFundTierValidator(), clock, new ArrayList<>());
    }
}
