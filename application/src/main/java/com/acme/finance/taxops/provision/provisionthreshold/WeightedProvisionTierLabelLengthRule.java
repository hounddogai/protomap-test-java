package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedProvisionTierLabelLengthRule(int maxLength) implements WeightedProvisionTierRule {
    @Override
    public List<String> check(WeightedProvisionTier item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
