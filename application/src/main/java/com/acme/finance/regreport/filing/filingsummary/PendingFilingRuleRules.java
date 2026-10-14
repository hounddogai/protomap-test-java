package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.List;

public final class PendingFilingRuleRules {
    private PendingFilingRuleRules() {}

    public static PendingFilingRuleValidator defaultPendingFilingRuleValidator() {
        return new PendingFilingRuleValidator(
                new ArrayList<>(List.of(
                        new PendingFilingRuleRequiredTitleRule("pending filing rule needs a value"),
                        new PendingFilingRuleCodeLengthRule(120),
                        new PendingFilingRuleRequiredCodeRule("pending filing rule needs this field"),
                        new PendingFilingRuleVersionRangeRule(120, 86400),
                        new PendingFilingRuleCodePrefixRule("ACM"),
                        new PendingFilingRulePrincipalRangeRule(5.9, 1824.8))));
    }
}
