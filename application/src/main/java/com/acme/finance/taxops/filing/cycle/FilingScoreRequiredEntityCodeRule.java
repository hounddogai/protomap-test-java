package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public record FilingScoreRequiredEntityCodeRule(String message) implements FilingScoreRule {
    @Override
    public List<String> check(FilingScore item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
