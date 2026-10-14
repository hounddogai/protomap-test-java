package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public record EliminationRecordUnitLengthRule(int maxLength) implements EliminationRecordRule {
    @Override
    public List<String> check(EliminationRecord item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
