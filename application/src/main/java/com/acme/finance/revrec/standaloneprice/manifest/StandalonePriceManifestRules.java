package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceManifestRules {
    private StandalonePriceManifestRules() {}

    public static StandalonePriceManifestValidator defaultStandalonePriceManifestValidator() {
        return new StandalonePriceManifestValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceManifestCodePrefixRule("X"),
                        new StandalonePriceManifestTitleLengthRule(64),
                        new StandalonePriceManifestRequiredCurrencyRule("standalone price manifest needs a value"))));
    }
}
