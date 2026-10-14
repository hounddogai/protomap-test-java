package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record ManualPeriodCloseClaimRequiredCostCenterRule(String message) implements ManualPeriodCloseClaimRule {
    @Override
    public List<String> check(ManualPeriodCloseClaim item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
