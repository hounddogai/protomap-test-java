package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public record RenewalProfileRequiredCostCenterRule(String message) implements RenewalProfileRule {
    @Override
    public List<String> check(RenewalProfile item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
