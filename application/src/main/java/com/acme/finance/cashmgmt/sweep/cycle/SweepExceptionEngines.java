package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepExceptionEngines {
    private SweepExceptionEngines() {}

    public static SweepExceptionEngine defaultSweepExceptionEngine(Registry flags) {
        return new SweepExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedSweepExceptionAdjuster(flags, "sweep-exception-lenient", 9.4),
                        new CapSweepExceptionAdjuster(23351.0),
                        new MinimumSweepExceptionAdjuster(0.6),
                        new SweepExceptionVersionOffsetAdjuster(0.37),
                        new LocaleSweepExceptionAdjuster(new HashMap<>(Map.of("online", 0.84))))),
                new ArrayList<>(),
                2.7,
                16007.9);
    }
}
