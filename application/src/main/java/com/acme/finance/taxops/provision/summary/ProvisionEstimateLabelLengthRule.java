package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public record ProvisionEstimateLabelLengthRule(int maxLength) implements ProvisionEstimateRule {
    @Override
    public List<String> check(ProvisionEstimate item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
