package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.List;

public record CashPositionSegmentRequiredTitleRule(String message) implements CashPositionSegmentRule {
    @Override
    public List<String> check(CashPositionSegment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
