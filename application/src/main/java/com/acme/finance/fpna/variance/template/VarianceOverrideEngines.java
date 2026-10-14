package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public final class VarianceOverrideEngines {
    private VarianceOverrideEngines() {}

    public static VarianceOverrideEngine defaultVarianceOverrideEngine() {
        return new VarianceOverrideEngine(
                new ArrayList<>(List.of(
                        new CapVarianceOverrideAdjuster(39259.0),
                        new MinimumVarianceOverrideAdjuster(13.2),
                        new RoundingVarianceOverrideAdjuster(0.05))),
                new ArrayList<>(),
                3.3,
                88795.9);
    }
}
