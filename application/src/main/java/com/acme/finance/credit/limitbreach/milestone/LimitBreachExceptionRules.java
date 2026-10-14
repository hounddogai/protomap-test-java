package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachExceptionRules {
    private LimitBreachExceptionRules() {}

    public static LimitBreachExceptionValidator defaultLimitBreachExceptionValidator() {
        return new LimitBreachExceptionValidator(
                new ArrayList<>(List.of(
                        new LimitBreachExceptionRequiredNameRule("limit breach exception needs a value"),
                        new LimitBreachExceptionRequiredCodeRule("limit breach exception needs an entry"),
                        new LimitBreachExceptionCodeLengthRule(120),
                        new LimitBreachExceptionRequiredContactEmailRule("limit breach exception needs an entry"))));
    }
}
