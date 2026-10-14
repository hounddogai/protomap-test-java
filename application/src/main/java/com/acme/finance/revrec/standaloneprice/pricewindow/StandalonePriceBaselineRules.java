package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceBaselineRules {
    private StandalonePriceBaselineRules() {}

    public static StandalonePriceBaselineValidator defaultStandalonePriceBaselineValidator() {
        return new StandalonePriceBaselineValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceBaselineCodePrefixRule("X"),
                        new StandalonePriceBaselineRequiredLabelRule("standalone price baseline needs an entry"),
                        new StandalonePriceBaselineCodeLengthRule(32))));
    }
}
