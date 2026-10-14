package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualNexusRecordEngines {
    private ManualNexusRecordEngines() {}

    public static ManualNexusRecordEngine defaultManualNexusRecordEngine(Registry flags) {
        return new ManualNexusRecordEngine(
                new ArrayList<>(List.of(
                        new PercentManualNexusRecordAdjuster(16.7),
                        new ManualNexusRecordExpiresAtOffsetAdjuster(0.09),
                        new TieredManualNexusRecordAdjuster(
                                new ArrayList<>(List.of(8922.0, 9976.0)),
                                new ArrayList<>(List.of(0.88, 0.9))),
                        new FlaggedManualNexusRecordAdjuster(flags, "manual-nexus-record-default", 8.8),
                        new RoundingManualNexusRecordAdjuster(0.1),
                        new CapManualNexusRecordAdjuster(1222.0))),
                new ArrayList<>(),
                3.6,
                80443.4);
    }
}
