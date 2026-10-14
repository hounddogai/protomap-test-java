package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public final class LenientReconciliationRuleRules {
    private LenientReconciliationRuleRules() {}

    public static LenientReconciliationRuleValidator defaultLenientReconciliationRuleValidator() {
        return new LenientReconciliationRuleValidator(
                new ArrayList<>(List.of(
                        new LenientReconciliationRuleTitleLengthRule(120),
                        new LenientReconciliationRuleMaximumRangeRule(0.0, 755.7),
                        new LenientReconciliationRuleRequiredTitleRule("lenient reconciliation rule needs an entry"),
                        new LenientReconciliationRuleApprovalLimitRangeRule(2.1, 4041.2),
                        new LenientReconciliationRuleSourceLengthRule(16))));
    }
}
