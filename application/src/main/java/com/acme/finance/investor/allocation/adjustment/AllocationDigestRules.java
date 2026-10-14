package com.acme.finance.investor.allocation.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class AllocationDigestRules {
    private AllocationDigestRules() {}

    public static AllocationDigestValidator defaultAllocationDigestValidator() {
        return new AllocationDigestValidator(
                new ArrayList<>(List.of(
                        new AllocationDigestLabelLengthRule(255),
                        new AllocationDigestRequiredLabelRule("allocation digest needs this field"),
                        new AllocationDigestCodeLengthRule(3600),
                        new AllocationDigestReviewerLengthRule(86400),
                        new AllocationDigestRequiredReviewerRule("allocation digest needs a value"),
                        new AllocationDigestCodePrefixRule("Q"))));
    }
}
