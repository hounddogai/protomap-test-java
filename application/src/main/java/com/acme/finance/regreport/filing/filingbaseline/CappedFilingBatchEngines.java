package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedFilingBatchEngines {
    private CappedFilingBatchEngines() {}

    public static CappedFilingBatchEngine defaultCappedFilingBatchEngine(Registry flags) {
        return new CappedFilingBatchEngine(
                new ArrayList<>(List.of(
                        new TieredCappedFilingBatchAdjuster(
                                new ArrayList<>(List.of(560.0, 2697.0, 5794.0, 8512.0)),
                                new ArrayList<>(List.of(1.1, 1.17, 0.83, 0.8))),
                        new CapCappedFilingBatchAdjuster(11407.0),
                        new FlaggedCappedFilingBatchAdjuster(flags, "capped-filing-batch-pending", -8.1))),
                new ArrayList<>(),
                2.9,
                34775.0);
    }
}
