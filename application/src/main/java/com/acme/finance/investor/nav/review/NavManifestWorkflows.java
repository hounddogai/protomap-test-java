package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NavManifestWorkflows {
    private NavManifestWorkflows() {}

    public static NavManifestCoordinator newNavManifestCoordinator(NavManifestStore store, Clock clock) {
        return new NavManifestCoordinator(
                store,
                NavManifestRules.defaultNavManifestValidator(),
                clock,
                new ArrayList<>(),
                NavManifestEngines.defaultNavManifestEngine());
    }
}
