package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnDigestEngines {
    private TaxReturnDigestEngines() {}

    public static TaxReturnDigestEngine defaultTaxReturnDigestEngine(Registry flags) {
        return new TaxReturnDigestEngine(
                new ArrayList<>(List.of(
                        new RoundingTaxReturnDigestAdjuster(5.0),
                        new FlaggedTaxReturnDigestAdjuster(flags, "tax-return-digest-lenient", 1.3),
                        new PercentTaxReturnDigestAdjuster(-19.7),
                        new TaxReturnDigestFloorValueOffsetAdjuster(0.34),
                        new SegmentTaxReturnDigestAdjuster(new HashMap<>(Map.of("online", 0.8, "east", 0.95))),
                        new TieredTaxReturnDigestAdjuster(
                                new ArrayList<>(List.of(1868.0, 2555.0)),
                                new ArrayList<>(List.of(0.82, 1.03))))),
                new ArrayList<>(),
                3.9,
                7963.3);
    }
}
