package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPeriodCloseAllocationRules {
    private WeightedPeriodCloseAllocationRules() {}

    public static WeightedPeriodCloseAllocationValidator defaultWeightedPeriodCloseAllocationValidator() {
        return new WeightedPeriodCloseAllocationValidator(
                new ArrayList<>(List.of(
                        new WeightedPeriodCloseAllocationRequiredCodeRule("weighted period close allocation needs an entry"),
                        new WeightedPeriodCloseAllocationCodeLengthRule(80),
                        new WeightedPeriodCloseAllocationLabelLengthRule(1000),
                        new WeightedPeriodCloseAllocationLedgerCodeLengthRule(16),
                        new WeightedPeriodCloseAllocationMarginRangeRule(2.2, 170.6),
                        new WeightedPeriodCloseAllocationCodePrefixRule("REF"))));
    }
}
