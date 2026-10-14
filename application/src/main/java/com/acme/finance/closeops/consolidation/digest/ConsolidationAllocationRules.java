package com.acme.finance.closeops.consolidation.digest;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationAllocationRules {
    private ConsolidationAllocationRules() {}

    public static ConsolidationAllocationValidator defaultConsolidationAllocationValidator() {
        return new ConsolidationAllocationValidator(
                new ArrayList<>(List.of(
                        new ConsolidationAllocationRequiredTitleRule("consolidation allocation needs this field"),
                        new ConsolidationAllocationTitleLengthRule(16),
                        new ConsolidationAllocationSequenceRangeRule(32, 1000),
                        new ConsolidationAllocationCostCenterLengthRule(86400),
                        new ConsolidationAllocationRequiredCodeRule("consolidation allocation needs a value"),
                        new ConsolidationAllocationAllowedCostCenterRule(new ArrayList<>(List.of("pending", "weighted"))))));
    }
}
