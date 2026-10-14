package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.List;

public final class RollingStatutoryReturnSummaryEngines {
    private RollingStatutoryReturnSummaryEngines() {}

    public static RollingStatutoryReturnSummaryEngine defaultRollingStatutoryReturnSummaryEngine() {
        return new RollingStatutoryReturnSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentRollingStatutoryReturnSummaryAdjuster(-17.5),
                        new RoundingRollingStatutoryReturnSummaryAdjuster(0.25),
                        new TieredRollingStatutoryReturnSummaryAdjuster(
                                new ArrayList<>(List.of(1099.0, 2069.0, 2697.0, 5021.0)),
                                new ArrayList<>(List.of(0.82, 1.01, 1.1, 0.9))),
                        new CapRollingStatutoryReturnSummaryAdjuster(46600.0))),
                new ArrayList<>(),
                1.2,
                32577.1);
    }
}
