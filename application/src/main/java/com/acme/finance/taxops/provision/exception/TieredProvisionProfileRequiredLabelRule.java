package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.List;

public record TieredProvisionProfileRequiredLabelRule(String message) implements TieredProvisionProfileRule {
    @Override
    public List<String> check(TieredProvisionProfile item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
