package com.acme.finance.credit.covenant.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class RollingCovenantCycleRules {
    private RollingCovenantCycleRules() {}

    public static RollingCovenantCycleValidator defaultRollingCovenantCycleValidator() {
        return new RollingCovenantCycleValidator(
                new ArrayList<>(List.of(
                        new RollingCovenantCycleRequiredNameRule("rolling covenant cycle needs a value"),
                        new RollingCovenantCycleRequiredCodeRule("rolling covenant cycle needs a value"),
                        new RollingCovenantCycleRequiredRegionRule("rolling covenant cycle needs a value"),
                        new RollingCovenantCycleRegionLengthRule(16),
                        new RollingCovenantCycleCodePrefixRule("Q"))));
    }
}
