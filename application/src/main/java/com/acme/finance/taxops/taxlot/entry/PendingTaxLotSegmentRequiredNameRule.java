package com.acme.finance.taxops.taxlot.entry;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotSegmentRequiredNameRule(String message) implements PendingTaxLotSegmentRule {
    @Override
    public List<String> check(PendingTaxLotSegment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
