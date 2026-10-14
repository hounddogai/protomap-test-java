package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public final class TieredNavRuleRules {
    private TieredNavRuleRules() {}

    public static TieredNavRuleValidator defaultTieredNavRuleValidator() {
        return new TieredNavRuleValidator(
                new ArrayList<>(List.of(
                        new TieredNavRuleRequiredTitleRule("tiered nav rule needs a value"),
                        new TieredNavRuleSequenceRangeRule(64, 1000),
                        new TieredNavRuleDurationMinutesRangeRule(80, 1000),
                        new TieredNavRuleRequiredCodeRule("tiered nav rule needs a value"),
                        new TieredNavRuleTitleLengthRule(64))));
    }
}
