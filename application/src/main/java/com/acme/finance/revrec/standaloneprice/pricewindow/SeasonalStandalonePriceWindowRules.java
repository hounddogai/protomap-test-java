package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalStandalonePriceWindowRules {
    private SeasonalStandalonePriceWindowRules() {}

    public static SeasonalStandalonePriceWindowValidator defaultSeasonalStandalonePriceWindowValidator() {
        return new SeasonalStandalonePriceWindowValidator(
                new ArrayList<>(List.of(
                        new SeasonalStandalonePriceWindowRequiredLabelRule("seasonal standalone price window needs a value"),
                        new SeasonalStandalonePriceWindowLabelLengthRule(16),
                        new SeasonalStandalonePriceWindowTitleLengthRule(32),
                        new SeasonalStandalonePriceWindowCodeLengthRule(1000))));
    }
}
