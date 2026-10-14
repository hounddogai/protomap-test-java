package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundAssignmentEngines {
    private FundAssignmentEngines() {}

    public static FundAssignmentEngine defaultFundAssignmentEngine(Registry flags) {
        return new FundAssignmentEngine(
                new ArrayList<>(List.of(
                        new PercentFundAssignmentAdjuster(-16.3),
                        new FlaggedFundAssignmentAdjuster(flags, "fund-assignment-seasonal", -7.5),
                        new MinimumFundAssignmentAdjuster(30.6),
                        new TieredFundAssignmentAdjuster(
                                new ArrayList<>(List.of(2384.0, 9165.0)),
                                new ArrayList<>(List.of(1.07, 0.96))),
                        new LabelFundAssignmentAdjuster(new HashMap<>(Map.of("online", 0.81, "west", 0.96, "south", 1.09))),
                        new RoundingFundAssignmentAdjuster(0.05))),
                new ArrayList<>(),
                4.1,
                77413.0);
    }
}
