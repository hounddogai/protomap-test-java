package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityPreferenceRules {
    private LiquidityPreferenceRules() {}

    public static LiquidityPreferenceValidator defaultLiquidityPreferenceValidator() {
        return new LiquidityPreferenceValidator(
                new ArrayList<>(List.of(
                        new LiquidityPreferenceNameLengthRule(32),
                        new LiquidityPreferenceRequiredNameRule("liquidity preference needs an entry"),
                        new LiquidityPreferenceEntityCodeLengthRule(64),
                        new LiquidityPreferenceOwnerIdLengthRule(32),
                        new LiquidityPreferenceRequiredOwnerIdRule("liquidity preference needs this field"))));
    }
}
