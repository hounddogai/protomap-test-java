package com.acme.finance.closeops.periodclose.closerule;

import java.util.ArrayList;
import java.util.List;

public final class CappedPeriodCloseRuleRules {
    private CappedPeriodCloseRuleRules() {}

    public static CappedPeriodCloseRuleValidator defaultCappedPeriodCloseRuleValidator() {
        return new CappedPeriodCloseRuleValidator(
                new ArrayList<>(List.of(
                        new CappedPeriodCloseRulePrincipalRangeRule(2.3, 1991.4),
                        new CappedPeriodCloseRuleRequiredCodeRule("capped period close rule needs this field"),
                        new CappedPeriodCloseRuleRequiredOwnerIdRule("capped period close rule needs this field"))));
    }
}
