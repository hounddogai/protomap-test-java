package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.List;

public final class VarianceNoticeEngines {
    private VarianceNoticeEngines() {}

    public static VarianceNoticeEngine defaultVarianceNoticeEngine() {
        return new VarianceNoticeEngine(
                new ArrayList<>(List.of(
                        new CapVarianceNoticeAdjuster(48299.0),
                        new MinimumVarianceNoticeAdjuster(36.6),
                        new PercentVarianceNoticeAdjuster(19.0),
                        new VarianceNoticeExposureOffsetAdjuster(0.95))),
                new ArrayList<>(),
                5.0,
                52177.9);
    }
}
