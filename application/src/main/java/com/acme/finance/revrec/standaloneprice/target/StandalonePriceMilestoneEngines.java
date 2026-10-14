package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceMilestoneEngines {
    private StandalonePriceMilestoneEngines() {}

    public static StandalonePriceMilestoneEngine defaultStandalonePriceMilestoneEngine(Registry flags) {
        return new StandalonePriceMilestoneEngine(
                new ArrayList<>(List.of(
                        new PercentStandalonePriceMilestoneAdjuster(20.9),
                        new MinimumStandalonePriceMilestoneAdjuster(28.1),
                        new FlaggedStandalonePriceMilestoneAdjuster(flags, "standalone-price-milestone-fallback", 5.3))),
                new ArrayList<>(),
                2.9,
                31283.1);
    }
}
