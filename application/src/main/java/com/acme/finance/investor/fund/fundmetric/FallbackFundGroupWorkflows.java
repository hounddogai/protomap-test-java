package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackFundGroupWorkflows {
    private FallbackFundGroupWorkflows() {}

    public static FallbackFundGroupManager newFallbackFundGroupManager(FallbackFundGroupStore store, Clock clock) {
        return new FallbackFundGroupManager(
                store,
                FallbackFundGroupRules.defaultFallbackFundGroupValidator(),
                clock,
                new ArrayList<>());
    }
}
