package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledLiquidityProfileRules {
    private ScheduledLiquidityProfileRules() {}

    public static ScheduledLiquidityProfileValidator defaultScheduledLiquidityProfileValidator() {
        return new ScheduledLiquidityProfileValidator(
                new ArrayList<>(List.of(
                        new ScheduledLiquidityProfileRequiredNameRule("scheduled liquidity profile needs an entry"),
                        new ScheduledLiquidityProfileRequiredInvoiceRefRule("scheduled liquidity profile needs this field"),
                        new ScheduledLiquidityProfileInvoiceRefLengthRule(120),
                        new ScheduledLiquidityProfileNameLengthRule(64),
                        new ScheduledLiquidityProfileRequiredChecksumRule("scheduled liquidity profile needs a value"),
                        new ScheduledLiquidityProfileSequenceRangeRule(255, 3600))));
    }
}
