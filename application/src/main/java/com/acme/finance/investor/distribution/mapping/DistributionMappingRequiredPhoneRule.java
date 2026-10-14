package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.List;

public record DistributionMappingRequiredPhoneRule(String message) implements DistributionMappingRule {
    @Override
    public List<String> check(DistributionMapping item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
