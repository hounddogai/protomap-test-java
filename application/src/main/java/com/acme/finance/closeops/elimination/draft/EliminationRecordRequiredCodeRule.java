package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public record EliminationRecordRequiredCodeRule(String message) implements EliminationRecordRule {
    @Override
    public List<String> check(EliminationRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
