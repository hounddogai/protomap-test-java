package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineRuleRules {
    private CreditLineRuleRules() {}

    public static CreditLineRuleValidator defaultCreditLineRuleValidator() {
        return new CreditLineRuleValidator(
                new ArrayList<>(List.of(
                        new CreditLineRuleCapacityRangeRule(16, 32),
                        new CreditLineRuleRequiredCodeRule("credit line rule needs this field"),
                        new CreditLineRuleScoreRangeRule(3.2, 3659.2),
                        new CreditLineRuleCodeLengthRule(1000))));
    }
}
