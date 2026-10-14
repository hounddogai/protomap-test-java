package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineSegmentRequiredFiscalPeriodRule(
        String message) implements WeightedCreditLineSegmentRule {
    @Override
    public List<String> check(WeightedCreditLineSegment item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
