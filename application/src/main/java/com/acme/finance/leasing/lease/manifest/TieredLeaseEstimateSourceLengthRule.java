package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredLeaseEstimateSourceLengthRule(int maxLength) implements TieredLeaseEstimateRule {
    @Override
    public List<String> check(TieredLeaseEstimate item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
