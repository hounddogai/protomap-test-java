package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public record LiquidityReservationRequiredTitleRule(String message) implements LiquidityReservationRule {
    @Override
    public List<String> check(LiquidityReservation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
