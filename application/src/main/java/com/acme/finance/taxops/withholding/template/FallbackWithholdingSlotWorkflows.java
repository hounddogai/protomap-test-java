package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackWithholdingSlotWorkflows {
    private FallbackWithholdingSlotWorkflows() {}

    public static FallbackWithholdingSlotWorkflow newFallbackWithholdingSlotWorkflow(FallbackWithholdingSlotStore store, Clock clock, Registry flags) {
        return new FallbackWithholdingSlotWorkflow(
                store,
                FallbackWithholdingSlotRules.defaultFallbackWithholdingSlotValidator(),
                clock,
                new ArrayList<>(),
                FallbackWithholdingSlotEngines.defaultFallbackWithholdingSlotEngine(flags));
    }
}
