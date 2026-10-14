package com.acme.finance.investor.distribution.rollup;

import java.util.ArrayList;
import java.util.List;

public record DistributionTargetRequiredCodeRule(String message) implements DistributionTargetRule {
    @Override
    public List<String> check(DistributionTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
