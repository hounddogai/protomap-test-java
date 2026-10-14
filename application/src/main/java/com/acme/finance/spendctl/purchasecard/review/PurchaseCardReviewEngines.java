package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardReviewEngines {
    private PurchaseCardReviewEngines() {}

    public static PurchaseCardReviewEngine defaultPurchaseCardReviewEngine(Registry flags) {
        return new PurchaseCardReviewEngine(
                new ArrayList<>(List.of(
                        new MinimumPurchaseCardReviewAdjuster(46.5),
                        new PurchaseCardReviewAmountOffsetAdjuster(1.47),
                        new FlaggedPurchaseCardReviewAdjuster(flags, "purchase-card-review-scheduled", 3.9),
                        new TieredPurchaseCardReviewAdjuster(
                                new ArrayList<>(List.of(37.0, 1033.0, 2564.0, 8057.0)),
                                new ArrayList<>(List.of(0.96, 1.09, 1.01, 1.12))),
                        new CapPurchaseCardReviewAdjuster(47555.0))),
                new ArrayList<>(),
                2.9,
                97182.6);
    }
}
