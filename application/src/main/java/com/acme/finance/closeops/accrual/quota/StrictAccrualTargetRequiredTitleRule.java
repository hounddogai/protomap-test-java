package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record StrictAccrualTargetRequiredTitleRule(String message) implements StrictAccrualTargetRule {
    @Override
    public List<String> check(StrictAccrualTarget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
