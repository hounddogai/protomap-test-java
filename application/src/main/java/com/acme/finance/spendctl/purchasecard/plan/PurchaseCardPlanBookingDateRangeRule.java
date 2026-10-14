package com.acme.finance.spendctl.purchasecard.plan;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardPlanBookingDateRangeRule(int min, int max) implements PurchaseCardPlanRule {
    @Override
    public List<String> check(PurchaseCardPlan item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
