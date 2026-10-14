package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundProfileWorkflows {
    private FundProfileWorkflows() {}

    public static FundProfileManager newFundProfileManager(FundProfileStore store, Clock clock) {
        return new FundProfileManager(store, FundProfileRules.defaultFundProfileValidator(), clock, new ArrayList<>());
    }
}
