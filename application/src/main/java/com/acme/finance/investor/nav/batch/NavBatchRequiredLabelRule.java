package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavBatchRequiredLabelRule(String message) implements NavBatchRule {
    @Override
    public List<String> check(NavBatch item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
