package com.acme.finance.regreport.filing.filingbaseline;

import java.util.ArrayList;
import java.util.List;

public record CappedFilingBatchRequiredTitleRule(String message) implements CappedFilingBatchRule {
    @Override
    public List<String> check(CappedFilingBatch item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
