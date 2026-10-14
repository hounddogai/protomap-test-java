package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundNoticeEngines {
    private FundNoticeEngines() {}

    public static FundNoticeEngine defaultFundNoticeEngine() {
        return new FundNoticeEngine(
                new ArrayList<>(List.of(
                        new RoundingFundNoticeAdjuster(5.0),
                        new PercentFundNoticeAdjuster(-14.0),
                        new TieredFundNoticeAdjuster(
                                new ArrayList<>(List.of(153.0, 3696.0, 5644.0)),
                                new ArrayList<>(List.of(1.12, 1.11, 0.95))),
                        new FundNoticeCapacityOffsetAdjuster(1.09),
                        new LabelFundNoticeAdjuster(new HashMap<>(Map.of("east", 1.22, "central", 1.1))))),
                new ArrayList<>(),
                1.7,
                61273.4);
    }
}
