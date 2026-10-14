package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public record ProvisionEstimateRequiredCodeRule(String message) implements ProvisionEstimateRule {
    @Override
    public List<String> check(ProvisionEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
