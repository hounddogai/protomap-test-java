package com.acme.finance.taxops.taxlot.metric;

import java.util.ArrayList;
import java.util.List;

public record TaxLotMetricSegmentLengthRule(int maxLength) implements TaxLotMetricRule {
    @Override
    public List<String> check(TaxLotMetric item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
