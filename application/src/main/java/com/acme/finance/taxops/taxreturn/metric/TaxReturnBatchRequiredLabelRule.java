package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnBatchRequiredLabelRule(String message) implements TaxReturnBatchRule {
    @Override
    public List<String> check(TaxReturnBatch item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
