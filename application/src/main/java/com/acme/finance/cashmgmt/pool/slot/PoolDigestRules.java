package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;

public final class PoolDigestRules {
    private PoolDigestRules() {}

    public static PoolDigestValidator defaultPoolDigestValidator() {
        return new PoolDigestValidator(
                new ArrayList<>(List.of(
                        new PoolDigestQuantityRangeRule(1000, 86400),
                        new PoolDigestReviewerLengthRule(80),
                        new PoolDigestRequiredNameRule("pool digest needs a value"),
                        new PoolDigestNotesLengthRule(86400),
                        new PoolDigestRequiredReviewerRule("pool digest needs a value"))));
    }
}
