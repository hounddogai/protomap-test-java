package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FundRequestWorkflows {
    private FundRequestWorkflows() {}

    public static FundRequestDesk newFundRequestDesk(FundRequestStore store, Clock clock, Registry flags) {
        return new FundRequestDesk(
                store,
                FundRequestRules.defaultFundRequestValidator(),
                clock,
                new ArrayList<>(),
                FundRequestEngines.defaultFundRequestEngine(flags));
    }
}
