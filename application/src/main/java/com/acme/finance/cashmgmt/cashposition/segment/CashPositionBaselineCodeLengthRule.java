package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record CashPositionBaselineCodeLengthRule(int maxLength) implements CashPositionBaselineRule {
    @Override
    public List<String> check(CashPositionBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
