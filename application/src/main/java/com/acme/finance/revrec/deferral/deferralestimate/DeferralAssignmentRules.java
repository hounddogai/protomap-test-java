package com.acme.finance.revrec.deferral.deferralestimate;

import java.util.ArrayList;
import java.util.List;

public final class DeferralAssignmentRules {
    private DeferralAssignmentRules() {}

    public static DeferralAssignmentValidator defaultDeferralAssignmentValidator() {
        return new DeferralAssignmentValidator(
                new ArrayList<>(List.of(
                        new DeferralAssignmentCodeLengthRule(86400),
                        new DeferralAssignmentCodePrefixRule("X"),
                        new DeferralAssignmentRetriesRangeRule(255, 3600),
                        new DeferralAssignmentDiscountRangeRule(0.4, 1818.0))));
    }
}
