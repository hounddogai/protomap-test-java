package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSweepPolicyRequiredLabelRule(String message) implements AdaptiveSweepPolicyRule {
    @Override
    public List<String> check(AdaptiveSweepPolicy item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
