package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public final class TieredSpendLimitRuleRules {
    private TieredSpendLimitRuleRules() {}

    public static TieredSpendLimitRuleValidator defaultTieredSpendLimitRuleValidator() {
        return new TieredSpendLimitRuleValidator(
                new ArrayList<>(List.of(
                        new TieredSpendLimitRuleDescriptionLengthRule(32),
                        new TieredSpendLimitRuleRequiredDescriptionRule("tiered spend limit rule needs this field"),
                        new TieredSpendLimitRuleAllowedDescriptionRule(new ArrayList<>()),
                        new TieredSpendLimitRuleRequiredCountryRule("tiered spend limit rule needs an entry"),
                        new TieredSpendLimitRuleInterestRateRangeRule(2.7, 1360.9),
                        new TieredSpendLimitRuleTaxRateRangeRule(4.4, 4257.6))));
    }
}
