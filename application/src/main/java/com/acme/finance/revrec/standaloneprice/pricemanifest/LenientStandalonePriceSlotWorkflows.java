package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientStandalonePriceSlotWorkflows {
    private LenientStandalonePriceSlotWorkflows() {}

    public static LenientStandalonePriceSlotWorkflow newLenientStandalonePriceSlotWorkflow(LenientStandalonePriceSlotStore store, Clock clock) {
        return new LenientStandalonePriceSlotWorkflow(
                store,
                LenientStandalonePriceSlotRules.defaultLenientStandalonePriceSlotValidator(),
                clock,
                new ArrayList<>(),
                LenientStandalonePriceSlotEngines.defaultLenientStandalonePriceSlotEngine());
    }
}
