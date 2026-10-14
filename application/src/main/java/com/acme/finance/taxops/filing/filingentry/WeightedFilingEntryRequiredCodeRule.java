package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.List;

public record WeightedFilingEntryRequiredCodeRule(String message) implements WeightedFilingEntryRule {
    @Override
    public List<String> check(WeightedFilingEntry item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
