package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public record ProvisionEstimateRequiredLabelRule(String message) implements ProvisionEstimateRule {
    @Override
    public List<String> check(ProvisionEstimate item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
