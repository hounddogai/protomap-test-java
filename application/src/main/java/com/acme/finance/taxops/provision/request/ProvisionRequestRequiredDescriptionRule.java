package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.List;

public record ProvisionRequestRequiredDescriptionRule(String message) implements ProvisionRequestRule {
    @Override
    public List<String> check(ProvisionRequest item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
