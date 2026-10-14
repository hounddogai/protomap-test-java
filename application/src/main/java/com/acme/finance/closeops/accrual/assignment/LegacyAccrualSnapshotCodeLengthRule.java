package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualSnapshotCodeLengthRule(int maxLength) implements LegacyAccrualSnapshotRule {
    @Override
    public List<String> check(LegacyAccrualSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
