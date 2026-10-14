package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.List;

public record ProvisionEntryRequiredTitleRule(String message) implements ProvisionEntryRule {
    @Override
    public List<String> check(ProvisionEntry item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
