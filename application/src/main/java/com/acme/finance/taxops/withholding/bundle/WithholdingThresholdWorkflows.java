package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WithholdingThresholdWorkflows {
    private WithholdingThresholdWorkflows() {}

    public static WithholdingThresholdManager newWithholdingThresholdManager(WithholdingThresholdStore store, Clock clock, Registry flags) {
        return new WithholdingThresholdManager(
                store,
                WithholdingThresholdRules.defaultWithholdingThresholdValidator(),
                clock,
                new ArrayList<>(),
                WithholdingThresholdEngines.defaultWithholdingThresholdEngine(flags));
    }
}
