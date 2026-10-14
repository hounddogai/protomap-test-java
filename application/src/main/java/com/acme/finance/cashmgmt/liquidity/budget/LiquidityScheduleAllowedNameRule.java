package com.acme.finance.cashmgmt.liquidity.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LiquidityScheduleAllowedNameRule(List<String> allowed) implements LiquidityScheduleRule {
    @Override
    public List<String> check(LiquiditySchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is blocked", item.getName())));
        }
        return new ArrayList<>();
    }
}
