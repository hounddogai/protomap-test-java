package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDistributionTargetRequiredCodeRule(String message) implements PrimaryDistributionTargetRule {
    @Override
    public List<String> check(PrimaryDistributionTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
