package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachSnapshotCodeLengthRule(int maxLength) implements ManualLimitBreachSnapshotRule {
    @Override
    public List<String> check(ManualLimitBreachSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
