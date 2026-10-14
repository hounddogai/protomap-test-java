package com.acme.finance.fpna.allocation.rollup;

import java.util.ArrayList;
import java.util.List;

public final class TieredAllocationRollupRules {
    private TieredAllocationRollupRules() {}

    public static TieredAllocationRollupValidator defaultTieredAllocationRollupValidator() {
        return new TieredAllocationRollupValidator(
                new ArrayList<>(List.of(
                        new TieredAllocationRollupAllowedLabelRule(new ArrayList<>(List.of("scheduled", "primary", "tiered"))),
                        new TieredAllocationRollupApprovalLimitRangeRule(1.8, 794.4),
                        new TieredAllocationRollupRequiredCodeRule("tiered allocation rollup needs an entry"))));
    }
}
