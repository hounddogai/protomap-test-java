package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryAllocationVarianceRules {
    private PrimaryAllocationVarianceRules() {}

    public static PrimaryAllocationVarianceValidator defaultPrimaryAllocationVarianceValidator() {
        return new PrimaryAllocationVarianceValidator(
                new ArrayList<>(List.of(
                        new PrimaryAllocationVarianceRequiredCodeRule("primary allocation variance needs an entry"),
                        new PrimaryAllocationVarianceBudgetRangeRule(8.6, 4149.9),
                        new PrimaryAllocationVarianceCodePrefixRule("X"),
                        new PrimaryAllocationVarianceNameLengthRule(32),
                        new PrimaryAllocationVarianceLabelLengthRule(32))));
    }
}
