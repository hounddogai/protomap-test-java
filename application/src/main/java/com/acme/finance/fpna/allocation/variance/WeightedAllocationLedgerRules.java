package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public final class WeightedAllocationLedgerRules {
    private WeightedAllocationLedgerRules() {}

    public static WeightedAllocationLedgerValidator defaultWeightedAllocationLedgerValidator() {
        return new WeightedAllocationLedgerValidator(
                new ArrayList<>(List.of(
                        new WeightedAllocationLedgerRequiredCodeRule("weighted allocation ledger needs this field"),
                        new WeightedAllocationLedgerRequiredContactEmailRule("weighted allocation ledger needs this field"),
                        new WeightedAllocationLedgerRequiredTitleRule("weighted allocation ledger needs an entry"),
                        new WeightedAllocationLedgerCodePrefixRule("Q"),
                        new WeightedAllocationLedgerContactEmailLengthRule(16),
                        new WeightedAllocationLedgerCodeLengthRule(120))));
    }
}
