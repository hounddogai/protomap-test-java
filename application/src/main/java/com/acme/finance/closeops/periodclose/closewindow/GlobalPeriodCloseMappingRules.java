package com.acme.finance.closeops.periodclose.closewindow;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPeriodCloseMappingRules {
    private GlobalPeriodCloseMappingRules() {}

    public static GlobalPeriodCloseMappingValidator defaultGlobalPeriodCloseMappingValidator() {
        return new GlobalPeriodCloseMappingValidator(
                new ArrayList<>(List.of(
                        new GlobalPeriodCloseMappingActiveGuardRule(64),
                        new GlobalPeriodCloseMappingCodeLengthRule(80),
                        new GlobalPeriodCloseMappingQuantityRangeRule(32, 3600),
                        new GlobalPeriodCloseMappingAllowedChannelRule(
                                new ArrayList<>(List.of("seasonal", "tiered", "rolling"))))));
    }
}
