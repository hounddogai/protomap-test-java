package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictWithholdingSlotEngines {
    private StrictWithholdingSlotEngines() {}

    public static StrictWithholdingSlotEngine defaultStrictWithholdingSlotEngine(Registry flags) {
        return new StrictWithholdingSlotEngine(
                new ArrayList<>(List.of(
                        new LabelStrictWithholdingSlotAdjuster(new HashMap<>(Map.of("west", 0.87, "north", 1.04))),
                        new FlaggedStrictWithholdingSlotAdjuster(flags, "strict-withholding-slot-regional", 0.9),
                        new TieredStrictWithholdingSlotAdjuster(
                                new ArrayList<>(List.of(2423.0, 4181.0, 7651.0)),
                                new ArrayList<>(List.of(0.97, 1.05, 0.8))),
                        new StrictWithholdingSlotEndsAtOffsetAdjuster(1.79),
                        new PercentStrictWithholdingSlotAdjuster(-18.8))),
                new ArrayList<>(),
                1.6,
                97323.3);
    }
}
