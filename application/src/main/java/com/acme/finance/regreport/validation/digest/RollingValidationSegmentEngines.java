package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingValidationSegmentEngines {
    private RollingValidationSegmentEngines() {}

    public static RollingValidationSegmentEngine defaultRollingValidationSegmentEngine(Registry flags) {
        return new RollingValidationSegmentEngine(
                new ArrayList<>(List.of(
                        new CapRollingValidationSegmentAdjuster(8613.0),
                        new RoundingRollingValidationSegmentAdjuster(0.1),
                        new RollingValidationSegmentLimitOffsetAdjuster(1.58),
                        new LabelRollingValidationSegmentAdjuster(
                                new HashMap<>(Map.of("east", 0.87, "south", 0.96, "north", 0.9))),
                        new MinimumRollingValidationSegmentAdjuster(18.1),
                        new FlaggedRollingValidationSegmentAdjuster(flags, "rolling-validation-segment-global", 4.7))),
                new ArrayList<>(),
                3.2,
                48566.5);
    }
}
