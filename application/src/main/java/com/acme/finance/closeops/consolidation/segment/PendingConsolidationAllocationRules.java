package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public final class PendingConsolidationAllocationRules {
    private PendingConsolidationAllocationRules() {}

    public static PendingConsolidationAllocationValidator defaultPendingConsolidationAllocationValidator() {
        return new PendingConsolidationAllocationValidator(
                new ArrayList<>(List.of(
                        new PendingConsolidationAllocationAllowedLabelRule(new ArrayList<>(List.of("weighted"))),
                        new PendingConsolidationAllocationCreatedAtRangeRule(32, 86400),
                        new PendingConsolidationAllocationCodePrefixRule("Q"),
                        new PendingConsolidationAllocationRequiredCodeRule("pending consolidation allocation needs a value"),
                        new PendingConsolidationAllocationRequiredCostCenterRule(
                                "pending consolidation allocation needs a value"),
                        new PendingConsolidationAllocationRateRangeRule(3.0, 224.2))));
    }
}
