package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientWithholdingSlotEngines {
    private LenientWithholdingSlotEngines() {}

    public static LenientWithholdingSlotEngine defaultLenientWithholdingSlotEngine() {
        return new LenientWithholdingSlotEngine(
                new ArrayList<>(List.of(
                        new LenientWithholdingSlotFloorValueOffsetAdjuster(1.17),
                        new PercentLenientWithholdingSlotAdjuster(-17.0),
                        new CapLenientWithholdingSlotAdjuster(24896.0),
                        new LabelLenientWithholdingSlotAdjuster(new HashMap<>(Map.of("retail", 1.29, "south", 1.34))))),
                new ArrayList<>(),
                1.1,
                3133.3);
    }
}
