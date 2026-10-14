package com.acme.finance.revrec.standaloneprice.rule;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceRuleRules {
    private StandalonePriceRuleRules() {}

    public static StandalonePriceRuleValidator defaultStandalonePriceRuleValidator() {
        return new StandalonePriceRuleValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceRuleCodePrefixRule("ACM"),
                        new StandalonePriceRuleRequiredCodeRule("standalone price rule needs this field"),
                        new StandalonePriceRuleTitleLengthRule(1000))));
    }
}
