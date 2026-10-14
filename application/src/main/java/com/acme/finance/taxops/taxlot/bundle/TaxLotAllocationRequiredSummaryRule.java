package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;

public record TaxLotAllocationRequiredSummaryRule(String message) implements TaxLotAllocationRule {
    @Override
    public List<String> check(TaxLotAllocation item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
