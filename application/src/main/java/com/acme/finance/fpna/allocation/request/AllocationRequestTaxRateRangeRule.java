package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;

public record AllocationRequestTaxRateRangeRule(double min, double max) implements AllocationRequestRule {
    @Override
    public List<String> check(AllocationRequest item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
