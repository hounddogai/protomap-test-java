package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachClaimRules {
    private LimitBreachClaimRules() {}

    public static LimitBreachClaimValidator defaultLimitBreachClaimValidator() {
        return new LimitBreachClaimValidator(
                new ArrayList<>(List.of(
                        new LimitBreachClaimRequiredNameRule("limit breach claim needs this field"),
                        new LimitBreachClaimRequiredCodeRule("limit breach claim needs a value"),
                        new LimitBreachClaimMarginRangeRule(5.3, 1281.7),
                        new LimitBreachClaimQuantityRangeRule(32, 64),
                        new LimitBreachClaimCodeLengthRule(80))));
    }
}
