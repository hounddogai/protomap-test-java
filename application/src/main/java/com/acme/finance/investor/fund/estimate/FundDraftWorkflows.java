package com.acme.finance.investor.fund.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FundDraftWorkflows {
    private FundDraftWorkflows() {}

    public static FundDraftCoordinator newFundDraftCoordinator(FundDraftStore store, Clock clock, Registry flags) {
        return new FundDraftCoordinator(
                store,
                FundDraftRules.defaultFundDraftValidator(),
                clock,
                new ArrayList<>(),
                FundDraftEngines.defaultFundDraftEngine(flags));
    }
}
