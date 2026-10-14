package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;

public record ProvisionVarianceRequiredRegionRule(String message) implements ProvisionVarianceRule {
    @Override
    public List<String> check(ProvisionVariance item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
