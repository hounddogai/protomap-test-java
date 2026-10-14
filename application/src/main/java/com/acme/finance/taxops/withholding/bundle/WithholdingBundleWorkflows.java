package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingBundleWorkflows {
    private WithholdingBundleWorkflows() {}

    public static WithholdingBundleDesk newWithholdingBundleDesk(WithholdingBundleStore store, Clock clock) {
        return new WithholdingBundleDesk(
                store,
                WithholdingBundleRules.defaultWithholdingBundleValidator(),
                clock,
                new ArrayList<>(),
                WithholdingBundleEngines.defaultWithholdingBundleEngine());
    }
}
