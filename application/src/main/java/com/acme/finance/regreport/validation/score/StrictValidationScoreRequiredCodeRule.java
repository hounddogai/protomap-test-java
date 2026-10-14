package com.acme.finance.regreport.validation.score;

import java.util.ArrayList;
import java.util.List;

public record StrictValidationScoreRequiredCodeRule(String message) implements StrictValidationScoreRule {
    @Override
    public List<String> check(StrictValidationScore item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
