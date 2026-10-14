package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalSweepSnapshotRequiredCategoryRule(String message) implements GlobalSweepSnapshotRule {
    @Override
    public List<String> check(GlobalSweepSnapshot item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
