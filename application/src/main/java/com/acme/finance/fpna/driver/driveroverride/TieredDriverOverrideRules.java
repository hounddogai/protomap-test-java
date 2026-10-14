package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;

public final class TieredDriverOverrideRules {
    private TieredDriverOverrideRules() {}

    public static TieredDriverOverrideValidator defaultTieredDriverOverrideValidator() {
        return new TieredDriverOverrideValidator(
                new ArrayList<>(List.of(
                        new TieredDriverOverrideRequiredSegmentRule("tiered driver override needs an entry"),
                        new TieredDriverOverrideLabelLengthRule(16),
                        new TieredDriverOverrideLimitRangeRule(16, 3600),
                        new TieredDriverOverrideCodePrefixRule("X"),
                        new TieredDriverOverrideRequiredCodeRule("tiered driver override needs a value"))));
    }
}
