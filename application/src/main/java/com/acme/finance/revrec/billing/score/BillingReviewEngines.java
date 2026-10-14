package com.acme.finance.revrec.billing.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingReviewEngines {
    private BillingReviewEngines() {}

    public static BillingReviewEngine defaultBillingReviewEngine(Registry flags) {
        return new BillingReviewEngine(
                new ArrayList<>(List.of(
                        new LabelBillingReviewAdjuster(new HashMap<>(Map.of("north", 0.98))),
                        new BillingReviewAmountOffsetAdjuster(1.11),
                        new TieredBillingReviewAdjuster(
                                new ArrayList<>(List.of(2974.0, 4423.0)),
                                new ArrayList<>(List.of(0.96, 0.89))),
                        new MinimumBillingReviewAdjuster(35.7),
                        new FlaggedBillingReviewAdjuster(flags, "billing-review-default", -3.3),
                        new PercentBillingReviewAdjuster(-5.8))),
                new ArrayList<>(),
                3.1,
                21455.8);
    }
}
