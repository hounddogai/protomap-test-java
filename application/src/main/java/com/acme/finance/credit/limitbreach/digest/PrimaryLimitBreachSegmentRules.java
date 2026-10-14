package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryLimitBreachSegmentRules {
    private PrimaryLimitBreachSegmentRules() {}

    public static PrimaryLimitBreachSegmentValidator defaultPrimaryLimitBreachSegmentValidator() {
        return new PrimaryLimitBreachSegmentValidator(
                new ArrayList<>(List.of(
                        new PrimaryLimitBreachSegmentRequiredCodeRule("primary limit breach segment needs a value"),
                        new PrimaryLimitBreachSegmentCodeLengthRule(16),
                        new PrimaryLimitBreachSegmentFiscalPeriodLengthRule(80),
                        new PrimaryLimitBreachSegmentRequiredNameRule("primary limit breach segment needs this field"),
                        new PrimaryLimitBreachSegmentAllowedNameRule(new ArrayList<>(List.of("tiered"))),
                        new PrimaryLimitBreachSegmentCreatedAtRangeRule(64, 80))));
    }
}
