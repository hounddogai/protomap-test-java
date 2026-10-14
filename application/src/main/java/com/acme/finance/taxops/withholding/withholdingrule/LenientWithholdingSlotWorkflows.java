package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientWithholdingSlotWorkflows {
    private LenientWithholdingSlotWorkflows() {}

    public static LenientWithholdingSlotDesk newLenientWithholdingSlotDesk(LenientWithholdingSlotStore store, Clock clock) {
        return new LenientWithholdingSlotDesk(
                store,
                LenientWithholdingSlotRules.defaultLenientWithholdingSlotValidator(),
                clock,
                new ArrayList<>(),
                LenientWithholdingSlotEngines.defaultLenientWithholdingSlotEngine());
    }
}
