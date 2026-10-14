package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedDeferralRecordEngines {
    private CappedDeferralRecordEngines() {}

    public static CappedDeferralRecordEngine defaultCappedDeferralRecordEngine() {
        return new CappedDeferralRecordEngine(
                new ArrayList<>(List.of(
                        new CapCappedDeferralRecordAdjuster(4083.0),
                        new CappedDeferralRecordInterestRateOffsetAdjuster(1.76),
                        new PercentCappedDeferralRecordAdjuster(-5.0),
                        new TieredCappedDeferralRecordAdjuster(
                                new ArrayList<>(List.of(6564.0, 9741.0, 9760.0)),
                                new ArrayList<>(List.of(0.83, 0.95, 0.82))),
                        new RoundingCappedDeferralRecordAdjuster(0.1),
                        new TitleCappedDeferralRecordAdjuster(new HashMap<>(Map.of("online", 1.32, "east", 0.86))))),
                new ArrayList<>(),
                3.2,
                77883.2);
    }
}
