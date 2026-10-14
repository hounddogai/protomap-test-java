package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public record ProvisionBaselineRequiredCodeRule(String message) implements ProvisionBaselineRule {
    @Override
    public List<String> check(ProvisionBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
