package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;

public record ProvisionMappingNameLengthRule(int maxLength) implements ProvisionMappingRule {
    @Override
    public List<String> check(ProvisionMapping item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
