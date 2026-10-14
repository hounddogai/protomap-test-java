package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepPolicyLabelLengthRule(int maxLength) implements PrimarySweepPolicyRule {
    @Override
    public List<String> check(PrimarySweepPolicy item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
