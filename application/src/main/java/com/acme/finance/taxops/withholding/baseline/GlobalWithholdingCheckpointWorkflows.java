package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalWithholdingCheckpointWorkflows {
    private GlobalWithholdingCheckpointWorkflows() {}

    public static GlobalWithholdingCheckpointService newGlobalWithholdingCheckpointService(GlobalWithholdingCheckpointStore store, Clock clock) {
        return new GlobalWithholdingCheckpointService(
                store,
                GlobalWithholdingCheckpointRules.defaultGlobalWithholdingCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
