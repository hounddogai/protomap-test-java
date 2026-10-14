package com.acme.finance.revrec.contract.variance;

import java.util.ArrayList;
import java.util.List;

public record ContractVarianceWindowDaysRangeRule(int min, int max) implements ContractVarianceRule {
    @Override
    public List<String> check(ContractVariance item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
