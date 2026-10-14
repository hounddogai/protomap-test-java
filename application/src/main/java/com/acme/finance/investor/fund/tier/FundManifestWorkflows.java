package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundManifestWorkflows {
    private FundManifestWorkflows() {}

    public static FundManifestService newFundManifestService(FundManifestStore store, Clock clock) {
        return new FundManifestService(
                store,
                FundManifestRules.defaultFundManifestValidator(),
                clock,
                new ArrayList<>(),
                FundManifestEngines.defaultFundManifestEngine());
    }
}
