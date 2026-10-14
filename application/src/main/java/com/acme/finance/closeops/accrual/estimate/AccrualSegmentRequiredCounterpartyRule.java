package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public record AccrualSegmentRequiredCounterpartyRule(String message) implements AccrualSegmentRule {
    @Override
    public List<String> check(AccrualSegment item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
