package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryDriverOverrideWorkflows {
    private PrimaryDriverOverrideWorkflows() {}

    public static PrimaryDriverOverrideService newPrimaryDriverOverrideService(PrimaryDriverOverrideStore store, Clock clock, Registry flags) {
        return new PrimaryDriverOverrideService(
                store,
                PrimaryDriverOverrideRules.defaultPrimaryDriverOverrideValidator(),
                clock,
                new ArrayList<>(),
                PrimaryDriverOverrideEngines.defaultPrimaryDriverOverrideEngine(flags));
    }
}
