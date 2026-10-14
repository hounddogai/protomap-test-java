package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public record TaxLotBatchRequiredTimezoneRule(String message) implements TaxLotBatchRule {
    @Override
    public List<String> check(TaxLotBatch item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
