package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedProvisionTierRequiredEntityCodeRule(String message) implements WeightedProvisionTierRule {
    @Override
    public List<String> check(WeightedProvisionTier item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
