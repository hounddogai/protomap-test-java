package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ProvisionSummaryRequiredCostCenterRule(String message) implements ProvisionSummaryRule {
    @Override
    public List<String> check(ProvisionSummary item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
