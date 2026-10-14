package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record DistributionBatchContactEmailLengthRule(int maxLength) implements DistributionBatchRule {
    @Override
    public List<String> check(DistributionBatch item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
