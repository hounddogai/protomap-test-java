package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSweepPolicyCodeLengthRule(int maxLength) implements AdaptiveSweepPolicyRule {
    @Override
    public List<String> check(AdaptiveSweepPolicy item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
