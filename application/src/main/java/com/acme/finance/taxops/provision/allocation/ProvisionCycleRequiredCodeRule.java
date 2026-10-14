package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionCycleRequiredCodeRule(String message) implements ProvisionCycleRule {
    @Override
    public List<String> check(ProvisionCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
