package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseRuleRules {
    private RightOfUseRuleRules() {}

    public static RightOfUseRuleValidator defaultRightOfUseRuleValidator() {
        return new RightOfUseRuleValidator(
                new ArrayList<>(List.of(
                        new RightOfUseRuleRequiredCodeRule("right of use rule needs an entry"),
                        new RightOfUseRuleGraceDaysRangeRule(16, 255),
                        new RightOfUseRuleUnitLengthRule(120),
                        new RightOfUseRuleRequiredUnitRule("right of use rule needs an entry"),
                        new RightOfUseRuleCodePrefixRule("REF"),
                        new RightOfUseRuleActiveGuardRule(86400))));
    }
}
