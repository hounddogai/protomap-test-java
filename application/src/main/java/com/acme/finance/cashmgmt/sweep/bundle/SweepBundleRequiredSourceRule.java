package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.ArrayList;
import java.util.List;

public record SweepBundleRequiredSourceRule(String message) implements SweepBundleRule {
    @Override
    public List<String> check(SweepBundle item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
