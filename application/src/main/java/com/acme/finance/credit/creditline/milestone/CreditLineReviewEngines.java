package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CreditLineReviewEngines {
    private CreditLineReviewEngines() {}

    public static CreditLineReviewEngine defaultCreditLineReviewEngine(Registry flags) {
        return new CreditLineReviewEngine(
                new ArrayList<>(List.of(
                        new FlaggedCreditLineReviewAdjuster(flags, "credit-line-review-weighted", -6.0),
                        new RoundingCreditLineReviewAdjuster(0.25),
                        new TieredCreditLineReviewAdjuster(
                                new ArrayList<>(List.of(3096.0, 3713.0)),
                                new ArrayList<>(List.of(0.92, 0.95))),
                        new CreditLineReviewLimitOffsetAdjuster(0.02))),
                new ArrayList<>(),
                0.9,
                98460.3);
    }
}
