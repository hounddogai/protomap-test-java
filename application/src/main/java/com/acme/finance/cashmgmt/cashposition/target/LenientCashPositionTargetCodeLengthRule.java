package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public record LenientCashPositionTargetCodeLengthRule(int maxLength) implements LenientCashPositionTargetRule {
    @Override
    public List<String> check(LenientCashPositionTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
