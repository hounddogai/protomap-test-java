package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public record CovenantBatchRetriesRangeRule(int min, int max) implements CovenantBatchRule {
    @Override
    public List<String> check(CovenantBatch item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
