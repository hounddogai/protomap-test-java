package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxReturnScoreEngines {
    private TaxReturnScoreEngines() {}

    public static TaxReturnScoreEngine defaultTaxReturnScoreEngine(Registry flags) {
        return new TaxReturnScoreEngine(
                new ArrayList<>(List.of(
                        new FlaggedTaxReturnScoreAdjuster(flags, "tax-return-score-rolling", 0.2),
                        new PercentTaxReturnScoreAdjuster(11.4),
                        new TaxReturnScoreThresholdOffsetAdjuster(1.6))),
                new ArrayList<>(),
                3.0,
                70621.3);
    }
}
