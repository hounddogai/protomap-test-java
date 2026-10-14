package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachTargetRules {
    private LimitBreachTargetRules() {}

    public static LimitBreachTargetValidator defaultLimitBreachTargetValidator() {
        return new LimitBreachTargetValidator(
                new ArrayList<>(List.of(
                        new LimitBreachTargetCodePrefixRule("Q"),
                        new LimitBreachTargetCounterpartyLengthRule(32),
                        new LimitBreachTargetRequiredCounterpartyRule("limit breach target needs an entry"))));
    }
}
