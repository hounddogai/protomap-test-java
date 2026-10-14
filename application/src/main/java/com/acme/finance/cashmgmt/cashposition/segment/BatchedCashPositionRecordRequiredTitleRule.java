package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedCashPositionRecordRequiredTitleRule(String message) implements BatchedCashPositionRecordRule {
    @Override
    public List<String> check(BatchedCashPositionRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
