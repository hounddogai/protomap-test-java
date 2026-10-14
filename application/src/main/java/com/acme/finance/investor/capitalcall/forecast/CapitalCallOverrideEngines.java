package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallOverrideEngines {
    private CapitalCallOverrideEngines() {}

    public static CapitalCallOverrideEngine defaultCapitalCallOverrideEngine(Registry flags) {
        return new CapitalCallOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumCapitalCallOverrideAdjuster(3.0),
                        new FlaggedCapitalCallOverrideAdjuster(flags, "capital-call-override-capped", -9.1),
                        new CapitalCallOverrideDiscountOffsetAdjuster(0.97),
                        new PercentCapitalCallOverrideAdjuster(-21.2),
                        new CapCapitalCallOverrideAdjuster(34681.0),
                        new TieredCapitalCallOverrideAdjuster(
                                new ArrayList<>(List.of(4316.0, 7376.0)),
                                new ArrayList<>(List.of(1.03, 1.01))))),
                new ArrayList<>(),
                1.0,
                91690.9);
    }
}
