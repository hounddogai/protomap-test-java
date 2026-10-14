package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityQuotaRules {
    private LiquidityQuotaRules() {}

    public static LiquidityQuotaValidator defaultLiquidityQuotaValidator() {
        return new LiquidityQuotaValidator(
                new ArrayList<>(List.of(
                        new LiquidityQuotaRequiredLabelRule("liquidity quota needs a value"),
                        new LiquidityQuotaRequiredCodeRule("liquidity quota needs an entry"),
                        new LiquidityQuotaTitleLengthRule(255))));
    }
}
