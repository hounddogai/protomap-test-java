package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public record ManualCashPositionBundleCodeLengthRule(int maxLength) implements ManualCashPositionBundleRule {
    @Override
    public List<String> check(ManualCashPositionBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
