package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionCycleLabelLengthRule(int maxLength) implements ProvisionCycleRule {
    @Override
    public List<String> check(ProvisionCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
