package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepRuleRequiredSourceRule(String message) implements PrimarySweepRuleRule {
    @Override
    public List<String> check(PrimarySweepRule item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
