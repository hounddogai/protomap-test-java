package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredLeaseEstimateTitleLengthRule(int maxLength) implements TieredLeaseEstimateRule {
    @Override
    public List<String> check(TieredLeaseEstimate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
