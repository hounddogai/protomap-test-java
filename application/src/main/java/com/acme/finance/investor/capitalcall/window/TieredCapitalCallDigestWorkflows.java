package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredCapitalCallDigestWorkflows {
    private TieredCapitalCallDigestWorkflows() {}

    public static TieredCapitalCallDigestDesk newTieredCapitalCallDigestDesk(TieredCapitalCallDigestStore store, Clock clock) {
        return new TieredCapitalCallDigestDesk(
                store,
                TieredCapitalCallDigestRules.defaultTieredCapitalCallDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
