package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedBillingSegmentEngines {
    private WeightedBillingSegmentEngines() {}

    public static WeightedBillingSegmentEngine defaultWeightedBillingSegmentEngine(Registry flags) {
        return new WeightedBillingSegmentEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedBillingSegmentAdjuster(
                                new ArrayList<>(List.of(6565.0, 8721.0, 9652.0)),
                                new ArrayList<>(List.of(0.87, 1.12, 1.07))),
                        new CountryWeightedBillingSegmentAdjuster(new HashMap<>(Map.of("central", 0.94))),
                        new CapWeightedBillingSegmentAdjuster(18384.0),
                        new WeightedBillingSegmentCreatedAtOffsetAdjuster(1.44),
                        new FlaggedWeightedBillingSegmentAdjuster(flags, "weighted-billing-segment-primary", -7.2),
                        new MinimumWeightedBillingSegmentAdjuster(3.5))),
                new ArrayList<>(),
                2.3,
                97816.2);
    }
}
