package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientCashPositionRuleRequiredSegmentRule(String message) implements LenientCashPositionRuleRule {
    @Override
    public List<String> check(LenientCashPositionRule item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
