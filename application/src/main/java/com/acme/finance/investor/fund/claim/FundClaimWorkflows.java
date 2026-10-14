package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FundClaimWorkflows {
    private FundClaimWorkflows() {}

    public static FundClaimService newFundClaimService(FundClaimStore store, Clock clock, Registry flags) {
        return new FundClaimService(
                store,
                FundClaimRules.defaultFundClaimValidator(),
                clock,
                new ArrayList<>(),
                FundClaimEngines.defaultFundClaimEngine(flags));
    }
}
