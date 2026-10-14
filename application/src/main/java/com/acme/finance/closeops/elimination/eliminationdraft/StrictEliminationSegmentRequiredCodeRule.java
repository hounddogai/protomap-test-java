package com.acme.finance.closeops.elimination.eliminationdraft;

import java.util.ArrayList;
import java.util.List;

public record StrictEliminationSegmentRequiredCodeRule(String message) implements StrictEliminationSegmentRule {
    @Override
    public List<String> check(StrictEliminationSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
