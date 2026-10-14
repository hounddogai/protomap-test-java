package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSweepGroupCodeLengthRule(int maxLength) implements AdaptiveSweepGroupRule {
    @Override
    public List<String> check(AdaptiveSweepGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
