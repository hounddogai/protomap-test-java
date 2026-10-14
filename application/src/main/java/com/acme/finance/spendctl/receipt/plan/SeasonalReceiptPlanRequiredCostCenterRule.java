package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.List;

public record SeasonalReceiptPlanRequiredCostCenterRule(String message) implements SeasonalReceiptPlanRule {
    @Override
    public List<String> check(SeasonalReceiptPlan item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
