package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalVarianceSlotEngines {
    private RegionalVarianceSlotEngines() {}

    public static RegionalVarianceSlotEngine defaultRegionalVarianceSlotEngine(Registry flags) {
        return new RegionalVarianceSlotEngine(
                new ArrayList<>(List.of(
                        new RegionalVarianceSlotRateOffsetAdjuster(0.38),
                        new RoundingRegionalVarianceSlotAdjuster(5.0),
                        new CapRegionalVarianceSlotAdjuster(26127.0),
                        new UnitRegionalVarianceSlotAdjuster(new HashMap<>(Map.of("east", 1.39))),
                        new FlaggedRegionalVarianceSlotAdjuster(flags, "regional-variance-slot-lenient", 4.1),
                        new MinimumRegionalVarianceSlotAdjuster(37.2))),
                new ArrayList<>(),
                2.5,
                11119.1);
    }
}
