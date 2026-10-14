package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundAgreementWorkflows {
    private FundAgreementWorkflows() {}

    public static FundAgreementManager newFundAgreementManager(FundAgreementStore store, Clock clock) {
        return new FundAgreementManager(
                store,
                FundAgreementRules.defaultFundAgreementValidator(),
                clock,
                new ArrayList<>(),
                FundAgreementEngines.defaultFundAgreementEngine());
    }
}
