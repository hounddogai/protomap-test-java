package com.acme.finance.cashmgmt.sweep.profile;

import java.util.ArrayList;
import java.util.List;

public record SweepProfileRequiredDescriptionRule(String message) implements SweepProfileRule {
    @Override
    public List<String> check(SweepProfile item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
