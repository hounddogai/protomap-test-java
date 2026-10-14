package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;

public record ProvisionMappingRequiredCodeRule(String message) implements ProvisionMappingRule {
    @Override
    public List<String> check(ProvisionMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
