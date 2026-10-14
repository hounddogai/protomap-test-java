package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceWindowRules {
    private StandalonePriceWindowRules() {}

    public static StandalonePriceWindowValidator defaultStandalonePriceWindowValidator() {
        return new StandalonePriceWindowValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceWindowCostCenterLengthRule(16),
                        new StandalonePriceWindowRequiredCodeRule("standalone price window needs this field"),
                        new StandalonePriceWindowCodeLengthRule(80),
                        new StandalonePriceWindowMarginRangeRule(9.1, 3286.2),
                        new StandalonePriceWindowCodePrefixRule("OPS"),
                        new StandalonePriceWindowLabelLengthRule(120))));
    }
}
