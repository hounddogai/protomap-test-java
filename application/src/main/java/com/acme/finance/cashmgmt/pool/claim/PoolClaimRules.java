package com.acme.finance.cashmgmt.pool.claim;

import java.util.ArrayList;
import java.util.List;

public final class PoolClaimRules {
    private PoolClaimRules() {}

    public static PoolClaimValidator defaultPoolClaimValidator() {
        return new PoolClaimValidator(
                new ArrayList<>(List.of(
                        new PoolClaimRequiredCodeRule("pool claim needs an entry"),
                        new PoolClaimRequiredLabelRule("pool claim needs a value"),
                        new PoolClaimAllowedCategoryRule(new ArrayList<>()),
                        new PoolClaimCodePrefixRule("REF"),
                        new PoolClaimArchivedGuardRule(0.5),
                        new PoolClaimTaxRateRangeRule(5.8, 2096.9))));
    }
}
