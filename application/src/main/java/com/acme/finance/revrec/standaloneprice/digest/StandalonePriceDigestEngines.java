package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceDigestEngines {
    private StandalonePriceDigestEngines() {}

    public static StandalonePriceDigestEngine defaultStandalonePriceDigestEngine(Registry flags) {
        return new StandalonePriceDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedStandalonePriceDigestAdjuster(flags, "standalone-price-digest-adaptive", -0.2),
                        new PercentStandalonePriceDigestAdjuster(-6.2),
                        new MinimumStandalonePriceDigestAdjuster(26.2),
                        new CapStandalonePriceDigestAdjuster(25796.0),
                        new RoundingStandalonePriceDigestAdjuster(0.05))),
                new ArrayList<>(),
                3.1,
                58975.3);
    }
}
