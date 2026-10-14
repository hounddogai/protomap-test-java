package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitSnapshotLabelLengthRule(int maxLength) implements SpendLimitSnapshotRule {
    @Override
    public List<String> check(SpendLimitSnapshot item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
