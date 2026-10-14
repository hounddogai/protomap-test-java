package com.acme.finance.credit.limitbreach.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachSnapshotCodeLengthRule(int maxLength) implements LimitBreachSnapshotRule {
    @Override
    public List<String> check(LimitBreachSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
