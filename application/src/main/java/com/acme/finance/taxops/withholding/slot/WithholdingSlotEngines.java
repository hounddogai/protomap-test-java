package com.acme.finance.taxops.withholding.slot;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingSlotEngines {
    private WithholdingSlotEngines() {}

    public static WithholdingSlotEngine defaultWithholdingSlotEngine() {
        return new WithholdingSlotEngine(
                new ArrayList<>(List.of(
                        new WithholdingSlotUpdatedAtOffsetAdjuster(0.48),
                        new CapWithholdingSlotAdjuster(27886.0),
                        new TieredWithholdingSlotAdjuster(
                                new ArrayList<>(List.of(5713.0, 9375.0)),
                                new ArrayList<>(List.of(1.15, 1.09))),
                        new RoundingWithholdingSlotAdjuster(0.5),
                        new PercentWithholdingSlotAdjuster(-3.3),
                        new MinimumWithholdingSlotAdjuster(1.7))),
                new ArrayList<>(),
                4.5,
                19728.5);
    }
}
