package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachAuditRules {
    private LimitBreachAuditRules() {}

    public static LimitBreachAuditValidator defaultLimitBreachAuditValidator() {
        return new LimitBreachAuditValidator(
                new ArrayList<>(List.of(
                        new LimitBreachAuditTagsLimitRule(255, new ArrayList<>()),
                        new LimitBreachAuditRequiredTitleRule("limit breach audit needs this field"),
                        new LimitBreachAuditSequenceRangeRule(1000, 86400),
                        new LimitBreachAuditCodePrefixRule("REF"),
                        new LimitBreachAuditRequiredNotesRule("limit breach audit needs this field"))));
    }
}
