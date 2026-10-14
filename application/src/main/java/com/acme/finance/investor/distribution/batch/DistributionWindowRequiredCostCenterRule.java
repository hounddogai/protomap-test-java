package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record DistributionWindowRequiredCostCenterRule(String message) implements DistributionWindowRule {
    @Override
    public List<String> check(DistributionWindow item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
