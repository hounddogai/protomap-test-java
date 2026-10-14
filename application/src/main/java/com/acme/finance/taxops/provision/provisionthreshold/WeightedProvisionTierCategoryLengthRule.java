package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedProvisionTierCategoryLengthRule(int maxLength) implements WeightedProvisionTierRule {
    @Override
    public List<String> check(WeightedProvisionTier item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
