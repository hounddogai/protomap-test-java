package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FundVarianceEngines {
    private FundVarianceEngines() {}

    public static FundVarianceEngine defaultFundVarianceEngine(Registry flags) {
        return new FundVarianceEngine(
                new ArrayList<>(List.of(
                        new MinimumFundVarianceAdjuster(47.2),
                        new RoundingFundVarianceAdjuster(1.0),
                        new PercentFundVarianceAdjuster(-7.3),
                        new FlaggedFundVarianceAdjuster(flags, "fund-variance-capped", 7.2))),
                new ArrayList<>(),
                4.1,
                62178.3);
    }
}
