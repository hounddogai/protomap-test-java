package com.acme.finance.regreport.validation.score;

import java.util.ArrayList;
import java.util.List;

public record StrictValidationScoreRequiredTitleRule(String message) implements StrictValidationScoreRule {
    @Override
    public List<String> check(StrictValidationScore item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
