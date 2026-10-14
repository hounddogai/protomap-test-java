package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public record EliminationBundleRequiredTitleRule(String message) implements EliminationBundleRule {
    @Override
    public List<String> check(EliminationBundle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
