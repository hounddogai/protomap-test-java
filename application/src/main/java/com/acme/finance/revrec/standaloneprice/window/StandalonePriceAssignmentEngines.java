package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceAssignmentEngines {
    private StandalonePriceAssignmentEngines() {}

    public static StandalonePriceAssignmentEngine defaultStandalonePriceAssignmentEngine(Registry flags) {
        return new StandalonePriceAssignmentEngine(
                new ArrayList<>(List.of(
                        new MinimumStandalonePriceAssignmentAdjuster(11.8),
                        new FlaggedStandalonePriceAssignmentAdjuster(flags, "standalone-price-assignment-primary", -5.0),
                        new SegmentStandalonePriceAssignmentAdjuster(new HashMap<>(Map.of("west", 1.24))))),
                new ArrayList<>(),
                4.8,
                28025.6);
    }
}
