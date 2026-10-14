package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceOverrideRules {
    private StandalonePriceOverrideRules() {}

    public static StandalonePriceOverrideValidator defaultStandalonePriceOverrideValidator() {
        return new StandalonePriceOverrideValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceOverrideCategoryLengthRule(16),
                        new StandalonePriceOverrideCapacityRangeRule(64, 255),
                        new StandalonePriceOverrideQuantityRangeRule(16, 64),
                        new StandalonePriceOverrideRequiredTitleRule("standalone price override needs a value"),
                        new StandalonePriceOverrideMaximumRangeRule(6.9, 3210.1))));
    }
}
