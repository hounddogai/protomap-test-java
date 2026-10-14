package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.List;

public record SeasonalReceiptPlanRequiredCodeRule(String message) implements SeasonalReceiptPlanRule {
    @Override
    public List<String> check(SeasonalReceiptPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
