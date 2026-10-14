package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public record ManualCashPositionBundleNameLengthRule(int maxLength) implements ManualCashPositionBundleRule {
    @Override
    public List<String> check(ManualCashPositionBundle item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
