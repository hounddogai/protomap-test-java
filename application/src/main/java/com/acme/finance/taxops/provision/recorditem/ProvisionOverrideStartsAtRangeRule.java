package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ProvisionOverrideStartsAtRangeRule(int min, int max) implements ProvisionOverrideRule {
    @Override
    public List<String> check(ProvisionOverride item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
