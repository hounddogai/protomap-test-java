package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record GlobalEliminationScoreRequiredNameRule(String message) implements GlobalEliminationScoreRule {
    @Override
    public List<String> check(GlobalEliminationScore item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
