package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public record AccrualBaselineRequiredSegmentRule(String message) implements AccrualBaselineRule {
    @Override
    public List<String> check(AccrualBaseline item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
