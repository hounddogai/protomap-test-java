package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingBatchRequiredNameRule(String message) implements GlobalFilingBatchRule {
    @Override
    public List<String> check(GlobalFilingBatch item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
