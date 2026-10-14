package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class FallbackSweepOverrideRules {
    private FallbackSweepOverrideRules() {}

    public static FallbackSweepOverrideValidator defaultFallbackSweepOverrideValidator() {
        return new FallbackSweepOverrideValidator(
                new ArrayList<>(List.of(
                        new FallbackSweepOverrideRequiredCodeRule("fallback sweep override needs this field"),
                        new FallbackSweepOverrideCodePrefixRule("ACM"),
                        new FallbackSweepOverrideTimezoneLengthRule(32))));
    }
}
