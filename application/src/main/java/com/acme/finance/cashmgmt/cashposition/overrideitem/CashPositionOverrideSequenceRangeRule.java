package com.acme.finance.cashmgmt.cashposition.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record CashPositionOverrideSequenceRangeRule(int min, int max) implements CashPositionOverrideRule {
    @Override
    public List<String> check(CashPositionOverride item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
