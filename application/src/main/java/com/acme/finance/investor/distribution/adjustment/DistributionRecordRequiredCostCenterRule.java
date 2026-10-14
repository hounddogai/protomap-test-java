package com.acme.finance.investor.distribution.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DistributionRecordRequiredCostCenterRule(String message) implements DistributionRecordRule {
    @Override
    public List<String> check(DistributionRecord item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
