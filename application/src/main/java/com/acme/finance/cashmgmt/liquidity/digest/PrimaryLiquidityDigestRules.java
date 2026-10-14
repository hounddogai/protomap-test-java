package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryLiquidityDigestRules {
    private PrimaryLiquidityDigestRules() {}

    public static PrimaryLiquidityDigestValidator defaultPrimaryLiquidityDigestValidator() {
        return new PrimaryLiquidityDigestValidator(
                new ArrayList<>(List.of(
                        new PrimaryLiquidityDigestAllowedTimezoneRule(new ArrayList<>(List.of("legacy"))),
                        new PrimaryLiquidityDigestRequiredCodeRule("primary liquidity digest needs this field"),
                        new PrimaryLiquidityDigestNameLengthRule(255))));
    }
}
