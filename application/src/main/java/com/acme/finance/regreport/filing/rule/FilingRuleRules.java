package com.acme.finance.regreport.filing.rule;

import java.util.ArrayList;
import java.util.List;

public final class FilingRuleRules {
    private FilingRuleRules() {}

    public static FilingRuleValidator defaultFilingRuleValidator() {
        return new FilingRuleValidator(
                new ArrayList<>(List.of(
                        new FilingRuleRequiredNotesRule("filing rule needs an entry"),
                        new FilingRuleStartsAtRangeRule(80, 120),
                        new FilingRuleRequiredNameRule("filing rule needs a value"),
                        new FilingRuleNameLengthRule(64),
                        new FilingRuleTagsLimitRule(1000, new ArrayList<>(List.of("rolling"))))));
    }
}
