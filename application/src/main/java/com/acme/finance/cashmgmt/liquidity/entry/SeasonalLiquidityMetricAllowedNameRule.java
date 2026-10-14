package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityMetricAllowedNameRule(List<String> allowed) implements SeasonalLiquidityMetricRule {
    @Override
    public List<String> check(SeasonalLiquidityMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is above maximum", item.getName())));
        }
        return new ArrayList<>();
    }
}
