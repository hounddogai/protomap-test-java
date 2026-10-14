package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public record AccrualSegmentCounterpartyLengthRule(int maxLength) implements AccrualSegmentRule {
    @Override
    public List<String> check(AccrualSegment item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
