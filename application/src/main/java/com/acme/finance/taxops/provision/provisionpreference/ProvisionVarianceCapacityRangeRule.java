package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;

public record ProvisionVarianceCapacityRangeRule(int min, int max) implements ProvisionVarianceRule {
    @Override
    public List<String> check(ProvisionVariance item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
