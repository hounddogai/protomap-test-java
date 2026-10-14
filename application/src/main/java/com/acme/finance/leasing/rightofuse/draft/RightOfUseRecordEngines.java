package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RightOfUseRecordEngines {
    private RightOfUseRecordEngines() {}

    public static RightOfUseRecordEngine defaultRightOfUseRecordEngine(Registry flags) {
        return new RightOfUseRecordEngine(
                new ArrayList<>(List.of(
                        new RoundingRightOfUseRecordAdjuster(1.0),
                        new PercentRightOfUseRecordAdjuster(3.4),
                        new FlaggedRightOfUseRecordAdjuster(flags, "right-of-use-record-strict", 8.0))),
                new ArrayList<>(),
                2.7,
                56716.8);
    }
}
