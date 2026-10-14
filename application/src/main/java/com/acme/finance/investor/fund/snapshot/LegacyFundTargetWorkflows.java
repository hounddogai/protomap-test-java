package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyFundTargetWorkflows {
    private LegacyFundTargetWorkflows() {}

    public static LegacyFundTargetDesk newLegacyFundTargetDesk(LegacyFundTargetStore store, Clock clock) {
        return new LegacyFundTargetDesk(
                store,
                LegacyFundTargetRules.defaultLegacyFundTargetValidator(),
                clock,
                new ArrayList<>(),
                LegacyFundTargetEngines.defaultLegacyFundTargetEngine());
    }
}
