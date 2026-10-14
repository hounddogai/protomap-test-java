package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record CappedTaxReturnBatchLabelLengthRule(int maxLength) implements CappedTaxReturnBatchRule {
    @Override
    public List<String> check(CappedTaxReturnBatch item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
