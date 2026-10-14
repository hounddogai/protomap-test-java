package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedAmortizationSummaryEngines {
    private BatchedAmortizationSummaryEngines() {}

    public static BatchedAmortizationSummaryEngine defaultBatchedAmortizationSummaryEngine(Registry flags) {
        return new BatchedAmortizationSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentBatchedAmortizationSummaryAdjuster(18.0),
                        new BatchedAmortizationSummaryAttemptsOffsetAdjuster(1.65),
                        new TieredBatchedAmortizationSummaryAdjuster(
                                new ArrayList<>(List.of(1675.0, 1755.0, 3736.0, 8103.0)),
                                new ArrayList<>(List.of(1.04, 1.13, 1.16, 1.04))),
                        new FlaggedBatchedAmortizationSummaryAdjuster(flags, "batched-amortization-summary-lenient", 5.9),
                        new CapBatchedAmortizationSummaryAdjuster(47177.0))),
                new ArrayList<>(),
                1.1,
                92129.7);
    }
}
