package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public record GlobalSweepBundleRequiredCategoryRule(String message) implements GlobalSweepBundleRule {
    @Override
    public List<String> check(GlobalSweepBundle item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
