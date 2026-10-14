package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledLiquidityRollupAllowedLabelRule(List<String> allowed) implements ScheduledLiquidityRollupRule {
    @Override
    public List<String> check(ScheduledLiquidityRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is below minimum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
