package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundScoreEngines {
    private FundScoreEngines() {}

    public static FundScoreEngine defaultFundScoreEngine() {
        return new FundScoreEngine(
                new ArrayList<>(List.of(
                        new MinimumFundScoreAdjuster(15.6),
                        new CountryFundScoreAdjuster(new HashMap<>(Map.of("online", 1.29))),
                        new RoundingFundScoreAdjuster(1.0),
                        new FundScoreTenorDaysOffsetAdjuster(0.36),
                        new PercentFundScoreAdjuster(-4.6))),
                new ArrayList<>(),
                0.3,
                40511.5);
    }
}
