package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public record SweepPolicyRequiredCodeRule(String message) implements SweepPolicyRule {
    @Override
    public List<String> check(SweepPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
