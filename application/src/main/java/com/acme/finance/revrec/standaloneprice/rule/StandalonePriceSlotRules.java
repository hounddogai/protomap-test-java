package com.acme.finance.revrec.standaloneprice.rule;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceSlotRules {
    private StandalonePriceSlotRules() {}

    public static StandalonePriceSlotValidator defaultStandalonePriceSlotValidator() {
        return new StandalonePriceSlotValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceSlotAllowedCodeRule(new ArrayList<>(List.of("primary"))),
                        new StandalonePriceSlotDescriptionLengthRule(64),
                        new StandalonePriceSlotMinimumRangeRule(5.3, 1902.1),
                        new StandalonePriceSlotRequiredNameRule("standalone price slot needs an entry"),
                        new StandalonePriceSlotRequiredCategoryRule("standalone price slot needs a value"),
                        new StandalonePriceSlotCodePrefixRule("Q"))));
    }
}
