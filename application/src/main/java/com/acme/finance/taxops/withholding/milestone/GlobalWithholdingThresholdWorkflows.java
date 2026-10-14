package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalWithholdingThresholdWorkflows {
    private GlobalWithholdingThresholdWorkflows() {}

    public static GlobalWithholdingThresholdDesk newGlobalWithholdingThresholdDesk(GlobalWithholdingThresholdStore store, Clock clock) {
        return new GlobalWithholdingThresholdDesk(
                store,
                GlobalWithholdingThresholdRules.defaultGlobalWithholdingThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
