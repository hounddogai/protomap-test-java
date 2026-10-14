package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepPolicyRequiredLabelRule(String message) implements PrimarySweepPolicyRule {
    @Override
    public List<String> check(PrimarySweepPolicy item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
