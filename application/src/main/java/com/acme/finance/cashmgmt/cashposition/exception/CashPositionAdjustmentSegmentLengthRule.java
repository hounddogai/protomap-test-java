package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAdjustmentSegmentLengthRule(int maxLength) implements CashPositionAdjustmentRule {
    @Override
    public List<String> check(CashPositionAdjustment item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
