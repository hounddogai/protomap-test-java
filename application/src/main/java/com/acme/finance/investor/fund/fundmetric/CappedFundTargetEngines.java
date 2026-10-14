package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedFundTargetEngines {
    private CappedFundTargetEngines() {}

    public static CappedFundTargetEngine defaultCappedFundTargetEngine(Registry flags) {
        return new CappedFundTargetEngine(
                new ArrayList<>(List.of(
                        new PercentCappedFundTargetAdjuster(-14.5),
                        new MinimumCappedFundTargetAdjuster(45.8),
                        new CappedFundTargetMarginOffsetAdjuster(1.76),
                        new FlaggedCappedFundTargetAdjuster(flags, "capped-fund-target-regional", -7.4))),
                new ArrayList<>(),
                2.1,
                15295.3);
    }
}
