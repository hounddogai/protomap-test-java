package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardScheduleRequiredRegionRule(String message) implements PurchaseCardScheduleRule {
    @Override
    public List<String> check(PurchaseCardSchedule item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
