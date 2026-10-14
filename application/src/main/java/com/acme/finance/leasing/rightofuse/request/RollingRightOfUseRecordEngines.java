package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingRightOfUseRecordEngines {
    private RollingRightOfUseRecordEngines() {}

    public static RollingRightOfUseRecordEngine defaultRollingRightOfUseRecordEngine(Registry flags) {
        return new RollingRightOfUseRecordEngine(
                new ArrayList<>(List.of(
                        new FlaggedRollingRightOfUseRecordAdjuster(flags, "rolling-right-of-use-record-primary", 2.1),
                        new TieredRollingRightOfUseRecordAdjuster(
                                new ArrayList<>(List.of(2844.0, 4523.0, 5523.0, 7886.0)),
                                new ArrayList<>(List.of(0.82, 0.98, 0.9, 0.82))),
                        new PercentRollingRightOfUseRecordAdjuster(9.2),
                        new RollingRightOfUseRecordCreatedAtOffsetAdjuster(1.39),
                        new TitleRollingRightOfUseRecordAdjuster(new HashMap<>(Map.of("central", 0.74, "north", 1.08))),
                        new CapRollingRightOfUseRecordAdjuster(15523.0))),
                new ArrayList<>(),
                3.8,
                35506.5);
    }
}
