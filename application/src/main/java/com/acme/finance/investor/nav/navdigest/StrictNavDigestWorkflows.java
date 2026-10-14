package com.acme.finance.investor.nav.navdigest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictNavDigestWorkflows {
    private StrictNavDigestWorkflows() {}

    public static StrictNavDigestCoordinator newStrictNavDigestCoordinator(StrictNavDigestStore store, Clock clock) {
        return new StrictNavDigestCoordinator(
                store,
                StrictNavDigestRules.defaultStrictNavDigestValidator(),
                clock,
                new ArrayList<>(),
                StrictNavDigestEngines.defaultStrictNavDigestEngine());
    }
}
