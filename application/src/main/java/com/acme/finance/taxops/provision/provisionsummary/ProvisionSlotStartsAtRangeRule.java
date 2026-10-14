package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public record ProvisionSlotStartsAtRangeRule(int min, int max) implements ProvisionSlotRule {
    @Override
    public List<String> check(ProvisionSlot item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
