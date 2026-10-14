package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseAssignmentEngines {
    private RightOfUseAssignmentEngines() {}

    public static RightOfUseAssignmentEngine defaultRightOfUseAssignmentEngine(Registry flags) {
        return new RightOfUseAssignmentEngine(
                new ArrayList<>(List.of(
                        new SourceRightOfUseAssignmentAdjuster(new HashMap<>(Map.of("west", 1.13))),
                        new FlaggedRightOfUseAssignmentAdjuster(flags, "right-of-use-assignment-regional", 0.6),
                        new RightOfUseAssignmentSequenceOffsetAdjuster(0.16),
                        new TieredRightOfUseAssignmentAdjuster(
                                new ArrayList<>(List.of(2246.0, 2952.0, 7641.0)),
                                new ArrayList<>(List.of(1.01, 0.91, 1.13))),
                        new CapRightOfUseAssignmentAdjuster(8822.0))),
                new ArrayList<>(),
                0.1,
                75529.7);
    }
}
