package com.acme.finance.cashmgmt.pool.target;

import java.util.ArrayList;
import java.util.List;

public final class PoolBaselineRules {
    private PoolBaselineRules() {}

    public static PoolBaselineValidator defaultPoolBaselineValidator() {
        return new PoolBaselineValidator(
                new ArrayList<>(List.of(
                        new PoolBaselineCodeLengthRule(120),
                        new PoolBaselineLabelLengthRule(86400),
                        new PoolBaselineRequiredLabelRule("pool baseline needs an entry"))));
    }
}
