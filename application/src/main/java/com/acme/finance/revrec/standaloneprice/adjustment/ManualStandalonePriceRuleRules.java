package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class ManualStandalonePriceRuleRules {
    private ManualStandalonePriceRuleRules() {}

    public static ManualStandalonePriceRuleValidator defaultManualStandalonePriceRuleValidator() {
        return new ManualStandalonePriceRuleValidator(
                new ArrayList<>(List.of(
                        new ManualStandalonePriceRuleRequiredTitleRule("manual standalone price rule needs a value"),
                        new ManualStandalonePriceRuleAllowedLocaleRule(new ArrayList<>(List.of("legacy", "weighted"))),
                        new ManualStandalonePriceRuleRegionLengthRule(86400))));
    }
}
