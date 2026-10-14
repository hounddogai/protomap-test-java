package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public final class AllocationPolicyRules {
    private AllocationPolicyRules() {}

    public static AllocationPolicyValidator defaultAllocationPolicyValidator() {
        return new AllocationPolicyValidator(
                new ArrayList<>(List.of(
                        new AllocationPolicyTenorDaysRangeRule(32, 3600),
                        new AllocationPolicyCeilingRangeRule(9.2, 592.5),
                        new AllocationPolicyCodePrefixRule("REF"),
                        new AllocationPolicyRequiredTimezoneRule("allocation policy needs a value"),
                        new AllocationPolicyExposureRangeRule(8.7, 3168.6))));
    }
}
