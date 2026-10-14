package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingThresholdEngines {
    private WithholdingThresholdEngines() {}

    public static WithholdingThresholdEngine defaultWithholdingThresholdEngine(Registry flags) {
        return new WithholdingThresholdEngine(
                new ArrayList<>(List.of(
                        new PercentWithholdingThresholdAdjuster(15.3),
                        new FlaggedWithholdingThresholdAdjuster(flags, "withholding-threshold-adaptive", 0.1),
                        new WithholdingThresholdExposureOffsetAdjuster(0.49),
                        new TieredWithholdingThresholdAdjuster(
                                new ArrayList<>(List.of(2136.0, 2176.0, 3227.0, 8043.0)),
                                new ArrayList<>(List.of(1.05, 1.14, 0.98, 0.94))),
                        new LabelWithholdingThresholdAdjuster(new HashMap<>(Map.of("south", 0.88))))),
                new ArrayList<>(),
                0.2,
                9444.1);
    }
}
