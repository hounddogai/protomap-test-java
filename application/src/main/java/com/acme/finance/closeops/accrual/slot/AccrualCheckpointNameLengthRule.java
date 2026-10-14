package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record AccrualCheckpointNameLengthRule(int maxLength) implements AccrualCheckpointRule {
    @Override
    public List<String> check(AccrualCheckpoint item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
