package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public final class PoolAssignmentRules {
    private PoolAssignmentRules() {}

    public static PoolAssignmentValidator defaultPoolAssignmentValidator() {
        return new PoolAssignmentValidator(
                new ArrayList<>(List.of(
                        new PoolAssignmentRequiredNameRule("pool assignment needs this field"),
                        new PoolAssignmentLabelLengthRule(255),
                        new PoolAssignmentCodePrefixRule("OPS"),
                        new PoolAssignmentMarginRangeRule(7.1, 1386.8))));
    }
}
