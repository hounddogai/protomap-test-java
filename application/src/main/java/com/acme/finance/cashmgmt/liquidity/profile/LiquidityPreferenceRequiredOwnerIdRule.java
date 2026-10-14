package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.List;

public record LiquidityPreferenceRequiredOwnerIdRule(String message) implements LiquidityPreferenceRule {
    @Override
    public List<String> check(LiquidityPreference item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
