package com.acme.finance.revrec.contract.batch;

import java.util.ArrayList;
import java.util.List;

public record ContractBatchCeilingRangeRule(double min, double max) implements ContractBatchRule {
    @Override
    public List<String> check(ContractBatch item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
