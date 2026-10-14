package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationBaselineApprovalLimitRangeRule(
        double min,
        double max) implements LegacyAllocationBaselineRule {
    @Override
    public List<String> check(LegacyAllocationBaseline item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
