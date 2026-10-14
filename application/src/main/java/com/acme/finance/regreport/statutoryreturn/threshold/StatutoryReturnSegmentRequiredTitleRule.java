package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnSegmentRequiredTitleRule(String message) implements StatutoryReturnSegmentRule {
    @Override
    public List<String> check(StatutoryReturnSegment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
