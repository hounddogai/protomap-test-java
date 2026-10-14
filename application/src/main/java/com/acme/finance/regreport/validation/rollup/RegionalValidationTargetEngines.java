package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalValidationTargetEngines {
    private RegionalValidationTargetEngines() {}

    public static RegionalValidationTargetEngine defaultRegionalValidationTargetEngine(Registry flags) {
        return new RegionalValidationTargetEngine(
                new ArrayList<>(List.of(
                        new LocaleRegionalValidationTargetAdjuster(
                                new HashMap<>(Map.of("east", 1.34, "south", 0.92, "north", 1.29))),
                        new TieredRegionalValidationTargetAdjuster(
                                new ArrayList<>(List.of(6182.0, 8744.0, 8787.0)),
                                new ArrayList<>(List.of(0.84, 0.82, 1.13))),
                        new PercentRegionalValidationTargetAdjuster(1.0),
                        new MinimumRegionalValidationTargetAdjuster(11.8),
                        new FlaggedRegionalValidationTargetAdjuster(flags, "regional-validation-target-pending", 2.6),
                        new RoundingRegionalValidationTargetAdjuster(0.5))),
                new ArrayList<>(),
                2.3,
                63875.9);
    }
}
