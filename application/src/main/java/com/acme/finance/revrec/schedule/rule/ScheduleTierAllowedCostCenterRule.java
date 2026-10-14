package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduleTierAllowedCostCenterRule(List<String> allowed) implements ScheduleTierRule {
    @Override
    public List<String> check(ScheduleTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is too long", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
