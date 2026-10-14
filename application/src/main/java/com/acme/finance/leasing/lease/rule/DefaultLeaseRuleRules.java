package com.acme.finance.leasing.lease.rule;

import java.util.ArrayList;
import java.util.List;

public final class DefaultLeaseRuleRules {
    private DefaultLeaseRuleRules() {}

    public static DefaultLeaseRuleValidator defaultDefaultLeaseRuleValidator() {
        return new DefaultLeaseRuleValidator(
                new ArrayList<>(List.of(
                        new DefaultLeaseRuleNotesLengthRule(1000),
                        new DefaultLeaseRuleRequiredCodeRule("default lease rule needs an entry"),
                        new DefaultLeaseRuleUpdatedAtRangeRule(255, 86400),
                        new DefaultLeaseRuleLabelLengthRule(255),
                        new DefaultLeaseRuleRequiredLabelRule("default lease rule needs an entry"),
                        new DefaultLeaseRuleAllowedTimezoneRule(new ArrayList<>()))));
    }
}
