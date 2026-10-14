package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.List;

public final class FallbackConsolidationAllocationRules {
    private FallbackConsolidationAllocationRules() {}

    public static FallbackConsolidationAllocationValidator defaultFallbackConsolidationAllocationValidator() {
        return new FallbackConsolidationAllocationValidator(
                new ArrayList<>(List.of(
                        new FallbackConsolidationAllocationRequiredCounterpartyRule(
                                "fallback consolidation allocation needs a value"),
                        new FallbackConsolidationAllocationCounterpartyLengthRule(3600),
                        new FallbackConsolidationAllocationThresholdRangeRule(2.1, 1354.8),
                        new FallbackConsolidationAllocationTitleLengthRule(64),
                        new FallbackConsolidationAllocationApprovalLimitRangeRule(0.4, 4848.8))));
    }
}
