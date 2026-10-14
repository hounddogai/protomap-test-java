package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public record DistributionLedgerRequiredCodeRule(String message) implements DistributionLedgerRule {
    @Override
    public List<String> check(DistributionLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
