package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalFundVarianceWorkflows {
    private GlobalFundVarianceWorkflows() {}

    public static GlobalFundVarianceDesk newGlobalFundVarianceDesk(GlobalFundVarianceStore store, Clock clock) {
        return new GlobalFundVarianceDesk(
                store,
                GlobalFundVarianceRules.defaultGlobalFundVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}
