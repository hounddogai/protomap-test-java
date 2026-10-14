package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalSweepGroupNameLengthRule(int maxLength) implements SeasonalSweepGroupRule {
    @Override
    public List<String> check(SeasonalSweepGroup item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
