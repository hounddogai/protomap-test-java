package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LiquidityReservationCodePrefixRule(String prefix) implements LiquidityReservationRule {
    @Override
    public List<String> check(LiquidityReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
