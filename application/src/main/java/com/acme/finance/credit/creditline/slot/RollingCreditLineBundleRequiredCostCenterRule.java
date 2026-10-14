package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public record RollingCreditLineBundleRequiredCostCenterRule(String message) implements RollingCreditLineBundleRule {
    @Override
    public List<String> check(RollingCreditLineBundle item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
