package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedCashPositionRecordNotesLengthRule(int maxLength) implements BatchedCashPositionRecordRule {
    @Override
    public List<String> check(BatchedCashPositionRecord item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
