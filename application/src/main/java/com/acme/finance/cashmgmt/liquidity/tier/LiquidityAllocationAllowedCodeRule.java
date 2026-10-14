package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LiquidityAllocationAllowedCodeRule(List<String> allowed) implements LiquidityAllocationRule {
    @Override
    public List<String> check(LiquidityAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
