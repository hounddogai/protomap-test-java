package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallBatchEngines {
    private CapitalCallBatchEngines() {}

    public static CapitalCallBatchEngine defaultCapitalCallBatchEngine(Registry flags) {
        return new CapitalCallBatchEngine(
                new ArrayList<>(List.of(
                        new PercentCapitalCallBatchAdjuster(-17.0),
                        new MinimumCapitalCallBatchAdjuster(46.1),
                        new FlaggedCapitalCallBatchAdjuster(flags, "capital-call-batch-capped", 2.0))),
                new ArrayList<>(),
                2.8,
                14464.7);
    }
}
