package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;

public record TaxLotAllocationSummaryLengthRule(int maxLength) implements TaxLotAllocationRule {
    @Override
    public List<String> check(TaxLotAllocation item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
