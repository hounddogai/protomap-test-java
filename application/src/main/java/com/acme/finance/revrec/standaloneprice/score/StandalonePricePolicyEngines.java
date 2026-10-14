package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePricePolicyEngines {
    private StandalonePricePolicyEngines() {}

    public static StandalonePricePolicyEngine defaultStandalonePricePolicyEngine(Registry flags) {
        return new StandalonePricePolicyEngine(
                new ArrayList<>(List.of(
                        new FlaggedStandalonePricePolicyAdjuster(flags, "standalone-price-policy-rolling", -9.8),
                        new StandalonePricePolicyBookingDateOffsetAdjuster(0.47),
                        new MinimumStandalonePricePolicyAdjuster(9.7),
                        new RoundingStandalonePricePolicyAdjuster(5.0),
                        new NameStandalonePricePolicyAdjuster(
                                new HashMap<>(Map.of("south", 1.08, "central", 1.13, "retail", 1.12))))),
                new ArrayList<>(),
                0.4,
                27344.9);
    }
}
