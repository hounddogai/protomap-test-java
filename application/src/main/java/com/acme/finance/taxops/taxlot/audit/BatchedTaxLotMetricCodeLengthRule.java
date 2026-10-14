package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.List;

public record BatchedTaxLotMetricCodeLengthRule(int maxLength) implements BatchedTaxLotMetricRule {
    @Override
    public List<String> check(BatchedTaxLotMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
