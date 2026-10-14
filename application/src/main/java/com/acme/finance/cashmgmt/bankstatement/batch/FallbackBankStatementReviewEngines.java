package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackBankStatementReviewEngines {
    private FallbackBankStatementReviewEngines() {}

    public static FallbackBankStatementReviewEngine defaultFallbackBankStatementReviewEngine(Registry flags) {
        return new FallbackBankStatementReviewEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackBankStatementReviewAdjuster(flags, "fallback-bank-statement-review-rolling", -9.9),
                        new RoundingFallbackBankStatementReviewAdjuster(0.25),
                        new FallbackBankStatementReviewMinimumOffsetAdjuster(0.09),
                        new TieredFallbackBankStatementReviewAdjuster(
                                new ArrayList<>(List.of(3569.0, 5404.0, 6597.0, 7148.0)),
                                new ArrayList<>(List.of(0.91, 0.92, 0.96, 1.03))),
                        new MinimumFallbackBankStatementReviewAdjuster(41.1),
                        new PercentFallbackBankStatementReviewAdjuster(-18.8))),
                new ArrayList<>(),
                0.6,
                97686.3);
    }
}
