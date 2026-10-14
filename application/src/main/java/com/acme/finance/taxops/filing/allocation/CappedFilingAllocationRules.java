package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public final class CappedFilingAllocationRules {
    private CappedFilingAllocationRules() {}

    public static CappedFilingAllocationValidator defaultCappedFilingAllocationValidator() {
        return new CappedFilingAllocationValidator(
                new ArrayList<>(List.of(
                        new CappedFilingAllocationPriorityRangeRule(64, 120),
                        new CappedFilingAllocationRequiredCodeRule("capped filing allocation needs an entry"),
                        new CappedFilingAllocationAttemptsRangeRule(32, 80),
                        new CappedFilingAllocationTitleLengthRule(80),
                        new CappedFilingAllocationRequiredCategoryRule("capped filing allocation needs a value"),
                        new CappedFilingAllocationRequiredReviewerRule("capped filing allocation needs an entry"))));
    }
}
