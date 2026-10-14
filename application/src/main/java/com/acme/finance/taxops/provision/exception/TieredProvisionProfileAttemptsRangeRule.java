package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.List;

public record TieredProvisionProfileAttemptsRangeRule(int min, int max) implements TieredProvisionProfileRule {
    @Override
    public List<String> check(TieredProvisionProfile item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
