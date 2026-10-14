package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachSnapshotRequiredCodeRule(String message) implements ManualLimitBreachSnapshotRule {
    @Override
    public List<String> check(ManualLimitBreachSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
