package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record AccrualSlotApprovalLimitRangeRule(double min, double max) implements AccrualSlotRule {
    @Override
    public List<String> check(AccrualSlot item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
