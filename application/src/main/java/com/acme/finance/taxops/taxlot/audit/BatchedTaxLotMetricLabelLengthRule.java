package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.List;

public record BatchedTaxLotMetricLabelLengthRule(int maxLength) implements BatchedTaxLotMetricRule {
    @Override
    public List<String> check(BatchedTaxLotMetric item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
