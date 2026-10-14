package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public record LeaseEstimateLabelLengthRule(int maxLength) implements LeaseEstimateRule {
    @Override
    public List<String> check(LeaseEstimate item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
