package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;
import java.util.List;

public final class FundRuleRules {
    private FundRuleRules() {}

    public static FundRuleValidator defaultFundRuleValidator() {
        return new FundRuleValidator(
                new ArrayList<>(List.of(
                        new FundRuleRequiredNameRule("fund rule needs a value"),
                        new FundRuleLimitRangeRule(80, 120),
                        new FundRuleNameLengthRule(86400),
                        new FundRuleCodePrefixRule("Q"))));
    }
}
