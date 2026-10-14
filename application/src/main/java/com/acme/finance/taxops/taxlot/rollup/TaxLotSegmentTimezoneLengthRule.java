package com.acme.finance.taxops.taxlot.rollup;

import java.util.ArrayList;
import java.util.List;

public record TaxLotSegmentTimezoneLengthRule(int maxLength) implements TaxLotSegmentRule {
    @Override
    public List<String> check(TaxLotSegment item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
