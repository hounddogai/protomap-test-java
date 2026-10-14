package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredValidationSegmentEngines {
    private TieredValidationSegmentEngines() {}

    public static TieredValidationSegmentEngine defaultTieredValidationSegmentEngine(Registry flags) {
        return new TieredValidationSegmentEngine(
                new ArrayList<>(List.of(
                        new TieredTieredValidationSegmentAdjuster(
                                new ArrayList<>(List.of(6985.0, 7254.0)),
                                new ArrayList<>(List.of(1.09, 0.96))),
                        new TieredValidationSegmentPrincipalOffsetAdjuster(0.96),
                        new MinimumTieredValidationSegmentAdjuster(13.3),
                        new FlaggedTieredValidationSegmentAdjuster(flags, "tiered-validation-segment-scheduled", -7.6))),
                new ArrayList<>(),
                3.8,
                3100.1);
    }
}
