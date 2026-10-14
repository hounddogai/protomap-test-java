package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingWithholdingThresholdEngines {
    private RollingWithholdingThresholdEngines() {}

    public static RollingWithholdingThresholdEngine defaultRollingWithholdingThresholdEngine(Registry flags) {
        return new RollingWithholdingThresholdEngine(
                new ArrayList<>(List.of(
                        new FlaggedRollingWithholdingThresholdAdjuster(flags, "rolling-withholding-threshold-regional", 1.8),
                        new MinimumRollingWithholdingThresholdAdjuster(45.6),
                        new PercentRollingWithholdingThresholdAdjuster(-11.9))),
                new ArrayList<>(),
                3.9,
                11852.8);
    }
}
