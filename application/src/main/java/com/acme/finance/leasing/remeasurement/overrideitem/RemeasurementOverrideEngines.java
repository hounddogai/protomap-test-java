package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementOverrideEngines {
    private RemeasurementOverrideEngines() {}

    public static RemeasurementOverrideEngine defaultRemeasurementOverrideEngine(Registry flags) {
        return new RemeasurementOverrideEngine(
                new ArrayList<>(List.of(
                        new TieredRemeasurementOverrideAdjuster(
                                new ArrayList<>(List.of(1412.0, 5361.0)),
                                new ArrayList<>(List.of(1.1, 0.93))),
                        new FlaggedRemeasurementOverrideAdjuster(flags, "remeasurement-override-fallback", 8.3),
                        new PercentRemeasurementOverrideAdjuster(21.1),
                        new TitleRemeasurementOverrideAdjuster(new HashMap<>(Map.of("east", 1.12, "central", 0.78))))),
                new ArrayList<>(),
                0.6,
                34784.6);
    }
}
