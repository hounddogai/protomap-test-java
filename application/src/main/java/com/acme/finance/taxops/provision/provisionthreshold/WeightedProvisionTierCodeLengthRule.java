package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedProvisionTierCodeLengthRule(int maxLength) implements WeightedProvisionTierRule {
    @Override
    public List<String> check(WeightedProvisionTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
