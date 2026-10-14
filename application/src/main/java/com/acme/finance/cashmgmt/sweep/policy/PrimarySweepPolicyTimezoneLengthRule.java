package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepPolicyTimezoneLengthRule(int maxLength) implements PrimarySweepPolicyRule {
    @Override
    public List<String> check(PrimarySweepPolicy item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
