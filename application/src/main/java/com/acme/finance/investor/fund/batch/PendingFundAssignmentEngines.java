package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingFundAssignmentEngines {
    private PendingFundAssignmentEngines() {}

    public static PendingFundAssignmentEngine defaultPendingFundAssignmentEngine(Registry flags) {
        return new PendingFundAssignmentEngine(
                new ArrayList<>(List.of(
                        new PendingFundAssignmentEndsAtOffsetAdjuster(0.45),
                        new MinimumPendingFundAssignmentAdjuster(5.5),
                        new FlaggedPendingFundAssignmentAdjuster(flags, "pending-fund-assignment-seasonal", 9.0),
                        new LabelPendingFundAssignmentAdjuster(new HashMap<>(Map.of("online", 0.88))))),
                new ArrayList<>(),
                2.6,
                10233.3);
    }
}
