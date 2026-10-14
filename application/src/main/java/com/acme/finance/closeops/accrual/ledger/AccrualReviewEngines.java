package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AccrualReviewEngines {
    private AccrualReviewEngines() {}

    public static AccrualReviewEngine defaultAccrualReviewEngine(Registry flags) {
        return new AccrualReviewEngine(
                new ArrayList<>(List.of(
                        new PercentAccrualReviewAdjuster(-13.2),
                        new MinimumAccrualReviewAdjuster(36.2),
                        new CapAccrualReviewAdjuster(49442.0),
                        new FlaggedAccrualReviewAdjuster(flags, "accrual-review-tiered", 3.6),
                        new RoundingAccrualReviewAdjuster(0.05),
                        new TieredAccrualReviewAdjuster(
                                new ArrayList<>(List.of(2934.0, 2956.0, 3871.0)),
                                new ArrayList<>(List.of(0.85, 0.9, 1.17))))),
                new ArrayList<>(),
                0.1,
                83270.7);
    }
}
