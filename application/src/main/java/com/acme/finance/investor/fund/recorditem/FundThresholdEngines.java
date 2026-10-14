package com.acme.finance.investor.fund.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundThresholdEngines {
    private FundThresholdEngines() {}

    public static FundThresholdEngine defaultFundThresholdEngine() {
        return new FundThresholdEngine(
                new ArrayList<>(List.of(
                        new CapFundThresholdAdjuster(25665.0),
                        new MinimumFundThresholdAdjuster(37.5),
                        new FundThresholdTenorDaysOffsetAdjuster(1.19),
                        new TieredFundThresholdAdjuster(
                                new ArrayList<>(List.of(2930.0, 3981.0, 5310.0)),
                                new ArrayList<>(List.of(1.04, 0.83, 0.91))),
                        new TitleFundThresholdAdjuster(new HashMap<>(Map.of("online", 0.78, "west", 0.93, "south", 1.01))))),
                new ArrayList<>(),
                4.2,
                65781.7);
    }
}
