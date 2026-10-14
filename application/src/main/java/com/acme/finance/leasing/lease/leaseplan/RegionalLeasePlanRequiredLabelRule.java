package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record RegionalLeasePlanRequiredLabelRule(String message) implements RegionalLeasePlanRule {
    @Override
    public List<String> check(RegionalLeasePlan item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
