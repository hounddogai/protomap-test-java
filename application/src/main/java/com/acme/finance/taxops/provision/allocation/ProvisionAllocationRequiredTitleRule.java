package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionAllocationRequiredTitleRule(String message) implements ProvisionAllocationRule {
    @Override
    public List<String> check(ProvisionAllocation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
