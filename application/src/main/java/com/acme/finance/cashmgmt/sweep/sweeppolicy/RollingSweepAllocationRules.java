package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public final class RollingSweepAllocationRules {
    private RollingSweepAllocationRules() {}

    public static RollingSweepAllocationValidator defaultRollingSweepAllocationValidator() {
        return new RollingSweepAllocationValidator(
                new ArrayList<>(List.of(
                        new RollingSweepAllocationCodeLengthRule(64),
                        new RollingSweepAllocationCodePrefixRule("X"),
                        new RollingSweepAllocationRegionLengthRule(255),
                        new RollingSweepAllocationRequiredCategoryRule("rolling sweep allocation needs this field"))));
    }
}
