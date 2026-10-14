package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class CappedValidationThresholdEngines {
    private CappedValidationThresholdEngines() {}

    public static CappedValidationThresholdEngine defaultCappedValidationThresholdEngine() {
        return new CappedValidationThresholdEngine(
                new ArrayList<>(List.of(
                        new CapCappedValidationThresholdAdjuster(46744.0),
                        new CappedValidationThresholdEndsAtOffsetAdjuster(1.94),
                        new RoundingCappedValidationThresholdAdjuster(0.25),
                        new TieredCappedValidationThresholdAdjuster(
                                new ArrayList<>(List.of(2909.0, 4847.0, 6859.0)),
                                new ArrayList<>(List.of(1.04, 1.19, 1.15))),
                        new MinimumCappedValidationThresholdAdjuster(11.6))),
                new ArrayList<>(),
                3.3,
                63478.8);
    }
}
