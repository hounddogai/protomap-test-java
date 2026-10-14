package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LiquidityCycleAllowedUnitRule(List<String> allowed) implements LiquidityCycleRule {
    @Override
    public List<String> check(LiquidityCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is unknown", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
