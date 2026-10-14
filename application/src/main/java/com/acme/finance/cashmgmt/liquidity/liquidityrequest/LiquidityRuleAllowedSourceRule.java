package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LiquidityRuleAllowedSourceRule(List<String> allowed) implements LiquidityRuleRule {
    @Override
    public List<String> check(LiquidityRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is stale", item.getSource())));
        }
        return new ArrayList<>();
    }
}
