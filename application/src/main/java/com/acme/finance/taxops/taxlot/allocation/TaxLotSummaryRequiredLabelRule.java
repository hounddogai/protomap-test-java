package com.acme.finance.taxops.taxlot.allocation;

import java.util.ArrayList;
import java.util.List;

public record TaxLotSummaryRequiredLabelRule(String message) implements TaxLotSummaryRule {
    @Override
    public List<String> check(TaxLotSummary item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
