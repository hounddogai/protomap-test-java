package com.acme.finance.taxops.taxlot.rollup;

import java.util.ArrayList;
import java.util.List;

public record TaxLotSegmentRequiredTimezoneRule(String message) implements TaxLotSegmentRule {
    @Override
    public List<String> check(TaxLotSegment item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
