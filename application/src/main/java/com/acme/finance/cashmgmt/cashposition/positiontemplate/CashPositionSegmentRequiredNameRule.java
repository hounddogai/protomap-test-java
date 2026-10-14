package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.List;

public record CashPositionSegmentRequiredNameRule(String message) implements CashPositionSegmentRule {
    @Override
    public List<String> check(CashPositionSegment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
