package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachDigestRules {
    private LimitBreachDigestRules() {}

    public static LimitBreachDigestValidator defaultLimitBreachDigestValidator() {
        return new LimitBreachDigestValidator(
                new ArrayList<>(List.of(
                        new LimitBreachDigestRequiredCodeRule("limit breach digest needs this field"),
                        new LimitBreachDigestActiveGuardRule(86400),
                        new LimitBreachDigestValueDateRangeRule(120, 3600),
                        new LimitBreachDigestAllowedExternalRefRule(new ArrayList<>(List.of("tiered", "capped"))),
                        new LimitBreachDigestRequiredExternalRefRule("limit breach digest needs a value"))));
    }
}
