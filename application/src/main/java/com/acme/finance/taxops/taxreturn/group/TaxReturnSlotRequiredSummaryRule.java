package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnSlotRequiredSummaryRule(String message) implements TaxReturnSlotRule {
    @Override
    public List<String> check(TaxReturnSlot item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
