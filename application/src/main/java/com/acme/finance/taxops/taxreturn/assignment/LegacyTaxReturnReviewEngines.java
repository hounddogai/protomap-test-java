package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyTaxReturnReviewEngines {
    private LegacyTaxReturnReviewEngines() {}

    public static LegacyTaxReturnReviewEngine defaultLegacyTaxReturnReviewEngine(Registry flags) {
        return new LegacyTaxReturnReviewEngine(
                new ArrayList<>(List.of(
                        new PercentLegacyTaxReturnReviewAdjuster(-21.0),
                        new CapLegacyTaxReturnReviewAdjuster(42343.0),
                        new MinimumLegacyTaxReturnReviewAdjuster(16.0),
                        new TieredLegacyTaxReturnReviewAdjuster(
                                new ArrayList<>(List.of(3598.0, 4284.0, 6765.0, 7202.0)),
                                new ArrayList<>(List.of(0.84, 1.08, 1.11, 1.05))),
                        new FlaggedLegacyTaxReturnReviewAdjuster(flags, "legacy-tax-return-review-lenient", -4.4),
                        new RoundingLegacyTaxReturnReviewAdjuster(0.1))),
                new ArrayList<>(),
                3.6,
                44435.0);
    }
}
