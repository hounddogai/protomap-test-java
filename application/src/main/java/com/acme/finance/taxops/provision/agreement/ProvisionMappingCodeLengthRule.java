package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;

public record ProvisionMappingCodeLengthRule(int maxLength) implements ProvisionMappingRule {
    @Override
    public List<String> check(ProvisionMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
