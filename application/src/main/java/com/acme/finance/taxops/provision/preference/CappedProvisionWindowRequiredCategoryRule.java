package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;

public record CappedProvisionWindowRequiredCategoryRule(String message) implements CappedProvisionWindowRule {
    @Override
    public List<String> check(CappedProvisionWindow item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
