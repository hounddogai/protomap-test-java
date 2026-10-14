package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DistributionRecordEngines {
    private DistributionRecordEngines() {}

    public static DistributionRecordEngine defaultDistributionRecordEngine(Registry flags) {
        return new DistributionRecordEngine(
                new ArrayList<>(List.of(
                        new DistributionRecordRetriesOffsetAdjuster(0.7),
                        new PercentDistributionRecordAdjuster(1.9),
                        new FlaggedDistributionRecordAdjuster(flags, "distribution-record-global", -1.8),
                        new CapDistributionRecordAdjuster(4296.0))),
                new ArrayList<>(),
                1.8,
                94281.3);
    }
}
