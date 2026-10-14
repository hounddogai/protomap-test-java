package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAdjustmentRequiredSegmentRule(String message) implements CashPositionAdjustmentRule {
    @Override
    public List<String> check(CashPositionAdjustment item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
