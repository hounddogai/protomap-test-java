package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ExposureBundleWorkflows {
    private ExposureBundleWorkflows() {}

    public static ExposureBundleDesk newExposureBundleDesk(ExposureBundleStore store, Clock clock, Registry flags) {
        return new ExposureBundleDesk(
                store,
                ExposureBundleRules.defaultExposureBundleValidator(),
                clock,
                new ArrayList<>(),
                ExposureBundleEngines.defaultExposureBundleEngine(flags));
    }
}
