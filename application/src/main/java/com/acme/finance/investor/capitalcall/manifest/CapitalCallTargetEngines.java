package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallTargetEngines {
    private CapitalCallTargetEngines() {}

    public static CapitalCallTargetEngine defaultCapitalCallTargetEngine(Registry flags) {
        return new CapitalCallTargetEngine(
                new ArrayList<>(List.of(
                        new FlaggedCapitalCallTargetAdjuster(flags, "capital-call-target-rolling", 7.9),
                        new CapCapitalCallTargetAdjuster(49836.0),
                        new CapitalCallTargetLimitOffsetAdjuster(0.52),
                        new RoundingCapitalCallTargetAdjuster(0.05))),
                new ArrayList<>(),
                4.2,
                74770.8);
    }
}
