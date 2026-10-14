package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitSnapshotRequiredCodeRule(String message) implements SpendLimitSnapshotRule {
    @Override
    public List<String> check(SpendLimitSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
