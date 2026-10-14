package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotReviewEngines {
    private TaxLotReviewEngines() {}

    public static TaxLotReviewEngine defaultTaxLotReviewEngine(Registry flags) {
        return new TaxLotReviewEngine(
                new ArrayList<>(List.of(
                        new CapTaxLotReviewAdjuster(28628.0),
                        new MinimumTaxLotReviewAdjuster(19.8),
                        new FlaggedTaxLotReviewAdjuster(flags, "tax-lot-review-lenient", -3.1))),
                new ArrayList<>(),
                4.5,
                40061.2);
    }
}
