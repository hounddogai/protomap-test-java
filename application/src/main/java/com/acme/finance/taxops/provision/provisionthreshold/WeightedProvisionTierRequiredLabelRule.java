package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedProvisionTierRequiredLabelRule(String message) implements WeightedProvisionTierRule {
    @Override
    public List<String> check(WeightedProvisionTier item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
