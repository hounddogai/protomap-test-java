package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationNoticeEngines {
    private AmortizationNoticeEngines() {}

    public static AmortizationNoticeEngine defaultAmortizationNoticeEngine() {
        return new AmortizationNoticeEngine(
                new ArrayList<>(List.of(
                        new SegmentAmortizationNoticeAdjuster(new HashMap<>(Map.of("online", 0.81))),
                        new TieredAmortizationNoticeAdjuster(
                                new ArrayList<>(List.of(3750.0, 4884.0, 7313.0)),
                                new ArrayList<>(List.of(1.14, 1.13, 0.89))),
                        new MinimumAmortizationNoticeAdjuster(25.4))),
                new ArrayList<>(),
                3.7,
                39211.9);
    }
}
