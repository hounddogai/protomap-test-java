package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;

public record CappedProvisionWindowRequiredTitleRule(String message) implements CappedProvisionWindowRule {
    @Override
    public List<String> check(CappedProvisionWindow item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
