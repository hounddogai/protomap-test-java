package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public record AmortizationBatchCapacityRangeRule(int min, int max) implements AmortizationBatchRule {
    @Override
    public List<String> check(AmortizationBatch item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
