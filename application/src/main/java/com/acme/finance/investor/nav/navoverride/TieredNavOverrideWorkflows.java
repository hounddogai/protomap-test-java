package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredNavOverrideWorkflows {
    private TieredNavOverrideWorkflows() {}

    public static TieredNavOverrideService newTieredNavOverrideService(TieredNavOverrideStore store, Clock clock) {
        return new TieredNavOverrideService(
                store,
                TieredNavOverrideRules.defaultTieredNavOverrideValidator(),
                clock,
                new ArrayList<>(),
                TieredNavOverrideEngines.defaultTieredNavOverrideEngine());
    }
}
