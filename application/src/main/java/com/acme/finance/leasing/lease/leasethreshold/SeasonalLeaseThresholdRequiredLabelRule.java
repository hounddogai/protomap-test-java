package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLeaseThresholdRequiredLabelRule(String message) implements SeasonalLeaseThresholdRule {
    @Override
    public List<String> check(SeasonalLeaseThreshold item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
