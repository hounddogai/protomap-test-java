package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public record CashPositionTargetCodeLengthRule(int maxLength) implements CashPositionTargetRule {
    @Override
    public List<String> check(CashPositionTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
