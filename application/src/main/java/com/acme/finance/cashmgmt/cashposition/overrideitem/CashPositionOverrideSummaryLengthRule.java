package com.acme.finance.cashmgmt.cashposition.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record CashPositionOverrideSummaryLengthRule(int maxLength) implements CashPositionOverrideRule {
    @Override
    public List<String> check(CashPositionOverride item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
