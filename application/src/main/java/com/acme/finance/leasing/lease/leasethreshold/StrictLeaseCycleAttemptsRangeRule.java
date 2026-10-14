package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;

public record StrictLeaseCycleAttemptsRangeRule(int min, int max) implements StrictLeaseCycleRule {
    @Override
    public List<String> check(StrictLeaseCycle item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
