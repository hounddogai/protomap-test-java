package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public final class AllocationRollupRules {
    private AllocationRollupRules() {}

    public static AllocationRollupValidator defaultAllocationRollupValidator() {
        return new AllocationRollupValidator(
                new ArrayList<>(List.of(
                        new AllocationRollupLedgerCodeLengthRule(86400),
                        new AllocationRollupCreatedAtRangeRule(16, 86400),
                        new AllocationRollupPrincipalRangeRule(1.0, 4204.2),
                        new AllocationRollupRequiredCostCenterRule("allocation rollup needs an entry"),
                        new AllocationRollupNameLengthRule(3600))));
    }
}
