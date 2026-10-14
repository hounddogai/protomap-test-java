package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public record StrictPurchaseCardScheduleRequiredCodeRule(String message) implements StrictPurchaseCardScheduleRule {
    @Override
    public List<String> check(StrictPurchaseCardSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
