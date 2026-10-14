package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ProvisionTierRequiredSummaryRule(String message) implements ProvisionTierRule {
    @Override
    public List<String> check(ProvisionTier item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
