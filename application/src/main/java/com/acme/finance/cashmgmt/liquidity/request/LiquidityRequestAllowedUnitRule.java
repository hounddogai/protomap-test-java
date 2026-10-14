package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LiquidityRequestAllowedUnitRule(List<String> allowed) implements LiquidityRequestRule {
    @Override
    public List<String> check(LiquidityRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is stale", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
