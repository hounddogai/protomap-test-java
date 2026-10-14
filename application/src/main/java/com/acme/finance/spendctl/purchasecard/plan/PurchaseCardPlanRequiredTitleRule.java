package com.acme.finance.spendctl.purchasecard.plan;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardPlanRequiredTitleRule(String message) implements PurchaseCardPlanRule {
    @Override
    public List<String> check(PurchaseCardPlan item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
