package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record CappedTaxReturnBatchRequiredLabelRule(String message) implements CappedTaxReturnBatchRule {
    @Override
    public List<String> check(CappedTaxReturnBatch item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
