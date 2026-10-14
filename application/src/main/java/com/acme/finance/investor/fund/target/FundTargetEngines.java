package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.List;

public final class FundTargetEngines {
    private FundTargetEngines() {}

    public static FundTargetEngine defaultFundTargetEngine() {
        return new FundTargetEngine(
                new ArrayList<>(List.of(
                        new MinimumFundTargetAdjuster(17.0),
                        new RoundingFundTargetAdjuster(0.05),
                        new PercentFundTargetAdjuster(-18.2),
                        new TieredFundTargetAdjuster(
                                new ArrayList<>(List.of(3516.0, 6526.0)),
                                new ArrayList<>(List.of(1.01, 1.16))),
                        new CapFundTargetAdjuster(16055.0))),
                new ArrayList<>(),
                2.9,
                81571.7);
    }
}
