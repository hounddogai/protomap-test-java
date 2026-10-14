package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public record SweepTargetRequiredCategoryRule(String message) implements SweepTargetRule {
    @Override
    public List<String> check(SweepTarget item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
