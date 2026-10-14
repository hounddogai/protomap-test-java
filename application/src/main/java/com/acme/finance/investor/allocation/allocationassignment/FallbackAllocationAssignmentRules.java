package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.List;

public final class FallbackAllocationAssignmentRules {
    private FallbackAllocationAssignmentRules() {}

    public static FallbackAllocationAssignmentValidator defaultFallbackAllocationAssignmentValidator() {
        return new FallbackAllocationAssignmentValidator(
                new ArrayList<>(List.of(
                        new FallbackAllocationAssignmentTitleLengthRule(16),
                        new FallbackAllocationAssignmentTimezoneLengthRule(255),
                        new FallbackAllocationAssignmentTaxRateRangeRule(8.0, 4536.4),
                        new FallbackAllocationAssignmentCodeLengthRule(64),
                        new FallbackAllocationAssignmentRequiredChecksumRule("fallback allocation assignment needs a value"),
                        new FallbackAllocationAssignmentRetriesRangeRule(255, 86400))));
    }
}
