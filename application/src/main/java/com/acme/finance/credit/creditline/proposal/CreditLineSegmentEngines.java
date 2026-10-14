package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineSegmentEngines {
    private CreditLineSegmentEngines() {}

    public static CreditLineSegmentEngine defaultCreditLineSegmentEngine() {
        return new CreditLineSegmentEngine(
                new ArrayList<>(List.of(
                        new CapCreditLineSegmentAdjuster(19993.0),
                        new TitleCreditLineSegmentAdjuster(new HashMap<>(Map.of("north", 0.94))),
                        new PercentCreditLineSegmentAdjuster(1.6),
                        new TieredCreditLineSegmentAdjuster(
                                new ArrayList<>(List.of(6857.0, 9284.0)),
                                new ArrayList<>(List.of(0.98, 1.15))),
                        new CreditLineSegmentBookingDateOffsetAdjuster(0.41))),
                new ArrayList<>(),
                2.9,
                22594.0);
    }
}
