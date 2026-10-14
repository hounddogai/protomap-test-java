package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record ScheduleTierRequiredCostCenterRule(String message) implements ScheduleTierRule {
    @Override
    public List<String> check(ScheduleTier item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
