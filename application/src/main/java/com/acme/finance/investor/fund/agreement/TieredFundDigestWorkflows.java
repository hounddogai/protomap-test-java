package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredFundDigestWorkflows {
    private TieredFundDigestWorkflows() {}

    public static TieredFundDigestCoordinator newTieredFundDigestCoordinator(TieredFundDigestStore store, Clock clock, Registry flags) {
        return new TieredFundDigestCoordinator(
                store,
                TieredFundDigestRules.defaultTieredFundDigestValidator(),
                clock,
                new ArrayList<>(),
                TieredFundDigestEngines.defaultTieredFundDigestEngine(flags));
    }
}
