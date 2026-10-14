package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public record EliminationBundleUnitLengthRule(int maxLength) implements EliminationBundleRule {
    @Override
    public List<String> check(EliminationBundle item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
