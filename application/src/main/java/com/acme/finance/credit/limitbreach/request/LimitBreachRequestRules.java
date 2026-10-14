package com.acme.finance.credit.limitbreach.request;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachRequestRules {
    private LimitBreachRequestRules() {}

    public static LimitBreachRequestValidator defaultLimitBreachRequestValidator() {
        return new LimitBreachRequestValidator(
                new ArrayList<>(List.of(
                        new LimitBreachRequestRequiredExternalRefRule("limit breach request needs an entry"),
                        new LimitBreachRequestLabelLengthRule(32),
                        new LimitBreachRequestCodePrefixRule("OPS"))));
    }
}
