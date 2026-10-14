package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record SweepRequestUnitLengthRule(int maxLength) implements SweepRequestRule {
    @Override
    public List<String> check(SweepRequest item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
