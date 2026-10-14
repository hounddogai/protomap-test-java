package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallMilestoneEngines {
    private CapitalCallMilestoneEngines() {}

    public static CapitalCallMilestoneEngine defaultCapitalCallMilestoneEngine(Registry flags) {
        return new CapitalCallMilestoneEngine(
                new ArrayList<>(List.of(
                        new LabelCapitalCallMilestoneAdjuster(new HashMap<>(Map.of("west", 1.17))),
                        new TieredCapitalCallMilestoneAdjuster(
                                new ArrayList<>(List.of(3899.0, 4795.0, 9116.0)),
                                new ArrayList<>(List.of(1.1, 1.16, 0.87))),
                        new CapitalCallMilestoneRevisionOffsetAdjuster(1.65),
                        new CapCapitalCallMilestoneAdjuster(10062.0),
                        new FlaggedCapitalCallMilestoneAdjuster(flags, "capital-call-milestone-manual", -9.6),
                        new PercentCapitalCallMilestoneAdjuster(-5.8))),
                new ArrayList<>(),
                1.5,
                78497.9);
    }
}
