package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepRuleDescriptionLengthRule(int maxLength) implements PrimarySweepRuleRule {
    @Override
    public List<String> check(PrimarySweepRule item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
