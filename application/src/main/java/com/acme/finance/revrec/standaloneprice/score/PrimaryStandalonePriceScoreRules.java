package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryStandalonePriceScoreRules {
    private PrimaryStandalonePriceScoreRules() {}

    public static PrimaryStandalonePriceScoreValidator defaultPrimaryStandalonePriceScoreValidator() {
        return new PrimaryStandalonePriceScoreValidator(
                new ArrayList<>(List.of(
                        new PrimaryStandalonePriceScoreCreatedAtRangeRule(32, 64),
                        new PrimaryStandalonePriceScoreQuantityRangeRule(16, 3600),
                        new PrimaryStandalonePriceScoreCodePrefixRule("REF"),
                        new PrimaryStandalonePriceScoreArchivedGuardRule(16),
                        new PrimaryStandalonePriceScoreAllowedCodeRule(new ArrayList<>(List.of("legacy", "batched"))))));
    }
}
