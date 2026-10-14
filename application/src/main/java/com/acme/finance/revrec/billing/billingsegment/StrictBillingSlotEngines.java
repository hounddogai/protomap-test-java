package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictBillingSlotEngines {
    private StrictBillingSlotEngines() {}

    public static StrictBillingSlotEngine defaultStrictBillingSlotEngine(Registry flags) {
        return new StrictBillingSlotEngine(
                new ArrayList<>(List.of(
                        new FlaggedStrictBillingSlotAdjuster(flags, "strict-billing-slot-legacy", 5.0),
                        new StrictBillingSlotAttemptsOffsetAdjuster(0.56),
                        new CapStrictBillingSlotAdjuster(46321.0),
                        new TitleStrictBillingSlotAdjuster(new HashMap<>(Map.of("online", 1.23, "east", 1.31))))),
                new ArrayList<>(),
                0.3,
                13325.8);
    }
}
