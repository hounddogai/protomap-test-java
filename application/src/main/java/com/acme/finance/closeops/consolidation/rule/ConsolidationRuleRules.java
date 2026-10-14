package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationRuleRules {
    private ConsolidationRuleRules() {}

    public static ConsolidationRuleValidator defaultConsolidationRuleValidator() {
        return new ConsolidationRuleValidator(
                new ArrayList<>(List.of(
                        new ConsolidationRuleCodeLengthRule(120),
                        new ConsolidationRulePrincipalRangeRule(2.8, 4606.8),
                        new ConsolidationRuleStartsAtRangeRule(16, 86400),
                        new ConsolidationRuleRequiredCodeRule("consolidation rule needs this field"),
                        new ConsolidationRuleRequiredLabelRule("consolidation rule needs an entry"))));
    }
}
