package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalDriverRecordEngines {
    private GlobalDriverRecordEngines() {}

    public static GlobalDriverRecordEngine defaultGlobalDriverRecordEngine(Registry flags) {
        return new GlobalDriverRecordEngine(
                new ArrayList<>(List.of(
                        new GlobalDriverRecordMaximumOffsetAdjuster(0.16),
                        new FlaggedGlobalDriverRecordAdjuster(flags, "global-driver-record-tiered", -1.9),
                        new RoundingGlobalDriverRecordAdjuster(0.1))),
                new ArrayList<>(),
                2.6,
                36569.8);
    }
}
