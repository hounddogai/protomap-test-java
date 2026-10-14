package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundPreferenceWorkflows {
    private FundPreferenceWorkflows() {}

    public static FundPreferenceDesk newFundPreferenceDesk(FundPreferenceStore store, Clock clock) {
        return new FundPreferenceDesk(
                store,
                FundPreferenceRules.defaultFundPreferenceValidator(),
                clock,
                new ArrayList<>());
    }
}
