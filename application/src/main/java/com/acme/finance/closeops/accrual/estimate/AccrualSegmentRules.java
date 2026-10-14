package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AccrualSegmentRules {
    private AccrualSegmentRules() {}

    public static AccrualSegmentValidator defaultAccrualSegmentValidator() {
        return new AccrualSegmentValidator(
                new ArrayList<>(List.of(
                        new AccrualSegmentCounterpartyLengthRule(1000),
                        new AccrualSegmentChecksumLengthRule(80),
                        new AccrualSegmentAllowedChecksumRule(new ArrayList<>(List.of("primary"))),
                        new AccrualSegmentRequiredCounterpartyRule("accrual segment needs an entry"),
                        new AccrualSegmentMinimumRangeRule(3.5, 3147.1),
                        new AccrualSegmentRequiredNameRule("accrual segment needs a value"))));
    }
}
