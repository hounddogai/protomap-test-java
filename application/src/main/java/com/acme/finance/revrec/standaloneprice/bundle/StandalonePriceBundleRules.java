package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceBundleRules {
    private StandalonePriceBundleRules() {}

    public static StandalonePriceBundleValidator defaultStandalonePriceBundleValidator() {
        return new StandalonePriceBundleValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceBundleRateRangeRule(9.5, 1348.3),
                        new StandalonePriceBundleCodeLengthRule(80),
                        new StandalonePriceBundleRequiredCodeRule("standalone price bundle needs an entry"),
                        new StandalonePriceBundleRequiredTitleRule("standalone price bundle needs a value"),
                        new StandalonePriceBundleArchivedGuardRule(3600))));
    }
}
