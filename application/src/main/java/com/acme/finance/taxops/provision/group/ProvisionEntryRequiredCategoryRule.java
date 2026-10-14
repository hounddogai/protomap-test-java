package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.List;

public record ProvisionEntryRequiredCategoryRule(String message) implements ProvisionEntryRule {
    @Override
    public List<String> check(ProvisionEntry item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
