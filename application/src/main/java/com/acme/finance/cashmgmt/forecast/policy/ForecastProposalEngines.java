package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.List;

public final class ForecastProposalEngines {
    private ForecastProposalEngines() {}

    public static ForecastProposalEngine defaultForecastProposalEngine() {
        return new ForecastProposalEngine(
                new ArrayList<>(List.of(
                        new CapForecastProposalAdjuster(42940.0),
                        new RoundingForecastProposalAdjuster(0.5),
                        new ForecastProposalDiscountOffsetAdjuster(0.27),
                        new MinimumForecastProposalAdjuster(40.6))),
                new ArrayList<>(),
                3.9,
                2769.4);
    }
}
