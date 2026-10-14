package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseRuleEngines {
    private RightOfUseRuleEngines() {}

    public static RightOfUseRuleEngine defaultRightOfUseRuleEngine() {
        return new RightOfUseRuleEngine(
                new ArrayList<>(List.of(
                        new RightOfUseRuleGraceDaysOffsetAdjuster(1.47),
                        new MinimumRightOfUseRuleAdjuster(11.9),
                        new CapRightOfUseRuleAdjuster(7236.0),
                        new TieredRightOfUseRuleAdjuster(
                                new ArrayList<>(List.of(2799.0, 3848.0, 5866.0, 8953.0)),
                                new ArrayList<>(List.of(1.16, 0.92, 1.06, 0.82))))),
                new ArrayList<>(),
                4.3,
                79556.2);
    }
}
