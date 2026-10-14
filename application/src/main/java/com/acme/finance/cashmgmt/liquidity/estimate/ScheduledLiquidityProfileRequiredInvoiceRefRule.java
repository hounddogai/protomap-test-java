package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLiquidityProfileRequiredInvoiceRefRule(String message) implements ScheduledLiquidityProfileRule {
    @Override
    public List<String> check(ScheduledLiquidityProfile item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
