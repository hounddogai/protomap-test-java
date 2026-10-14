package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepTierRequiredLabelRule(String message) implements PrimarySweepTierRule {
    @Override
    public List<String> check(PrimarySweepTier item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
