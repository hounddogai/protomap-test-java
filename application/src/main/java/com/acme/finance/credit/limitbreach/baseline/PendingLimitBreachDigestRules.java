package com.acme.finance.credit.limitbreach.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PendingLimitBreachDigestRules {
    private PendingLimitBreachDigestRules() {}

    public static PendingLimitBreachDigestValidator defaultPendingLimitBreachDigestValidator() {
        return new PendingLimitBreachDigestValidator(
                new ArrayList<>(List.of(
                        new PendingLimitBreachDigestRequiredCountryRule("pending limit breach digest needs an entry"),
                        new PendingLimitBreachDigestCapacityRangeRule(32, 80),
                        new PendingLimitBreachDigestAllowedLabelRule(new ArrayList<>(List.of("capped", "seasonal", "global"))))));
    }
}
