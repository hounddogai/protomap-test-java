package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundScheduleWorkflows {
    private FundScheduleWorkflows() {}

    public static FundScheduleService newFundScheduleService(FundScheduleStore store, Clock clock) {
        return new FundScheduleService(
                store,
                FundScheduleRules.defaultFundScheduleValidator(),
                clock,
                new ArrayList<>(),
                FundScheduleEngines.defaultFundScheduleEngine());
    }
}
