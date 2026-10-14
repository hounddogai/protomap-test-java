package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualAdjustmentSummaryLengthRule(int maxLength) implements LegacyAccrualAdjustmentRule {
    @Override
    public List<String> check(LegacyAccrualAdjustment item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
