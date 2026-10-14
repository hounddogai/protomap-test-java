package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalFilingBatchEngines {
    private GlobalFilingBatchEngines() {}

    public static GlobalFilingBatchEngine defaultGlobalFilingBatchEngine(Registry flags) {
        return new GlobalFilingBatchEngine(
                new ArrayList<>(List.of(
                        new GlobalFilingBatchGraceDaysOffsetAdjuster(1.56),
                        new SourceGlobalFilingBatchAdjuster(new HashMap<>(Map.of("east", 0.95))),
                        new MinimumGlobalFilingBatchAdjuster(6.1),
                        new RoundingGlobalFilingBatchAdjuster(0.05),
                        new PercentGlobalFilingBatchAdjuster(-12.6),
                        new FlaggedGlobalFilingBatchAdjuster(flags, "global-filing-batch-batched", 2.5))),
                new ArrayList<>(),
                0.3,
                53896.6);
    }
}
