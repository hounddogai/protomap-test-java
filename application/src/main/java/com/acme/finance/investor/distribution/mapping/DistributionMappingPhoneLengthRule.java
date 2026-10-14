package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.List;

public record DistributionMappingPhoneLengthRule(int maxLength) implements DistributionMappingRule {
    @Override
    public List<String> check(DistributionMapping item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
