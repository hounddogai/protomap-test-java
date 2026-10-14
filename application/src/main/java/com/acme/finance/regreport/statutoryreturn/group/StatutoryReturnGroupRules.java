package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnGroupRules {
    private StatutoryReturnGroupRules() {}

    public static StatutoryReturnGroupValidator defaultStatutoryReturnGroupValidator() {
        return new StatutoryReturnGroupValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnGroupRequiredGlAccountRule("statutory return group needs an entry"),
                        new StatutoryReturnGroupRequiredLabelRule("statutory return group needs an entry"),
                        new StatutoryReturnGroupGraceDaysRangeRule(1000, 3600),
                        new StatutoryReturnGroupQuantityRangeRule(3600, 86400),
                        new StatutoryReturnGroupRatioRangeRule(4.1, 2886.9))));
    }
}
