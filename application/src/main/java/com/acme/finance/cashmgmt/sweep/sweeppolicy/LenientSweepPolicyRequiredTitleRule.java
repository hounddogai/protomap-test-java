package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public record LenientSweepPolicyRequiredTitleRule(String message) implements LenientSweepPolicyRule {
    @Override
    public List<String> check(LenientSweepPolicy item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
