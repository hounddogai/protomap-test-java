package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionRuleRules {
    private CashPositionRuleRules() {}

    public static CashPositionRuleValidator defaultCashPositionRuleValidator() {
        return new CashPositionRuleValidator(
                new ArrayList<>(List.of(
                        new CashPositionRuleRequiredLabelRule("cash position rule needs an entry"),
                        new CashPositionRuleRequiredExternalRefRule("cash position rule needs this field"),
                        new CashPositionRuleNameLengthRule(3600),
                        new CashPositionRuleLabelLengthRule(120),
                        new CashPositionRuleRequiredNameRule("cash position rule needs an entry"),
                        new CashPositionRulePrincipalRangeRule(9.0, 427.6))));
    }
}
