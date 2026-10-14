package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public record WithholdingAdjustmentRequiredCostCenterRule(String message) implements WithholdingAdjustmentRule {
    @Override
    public List<String> check(WithholdingAdjustment item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
