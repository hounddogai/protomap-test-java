package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackValidationDraftScoreRangeRule(double min, double max) implements FallbackValidationDraftRule {
    @Override
    public List<String> check(FallbackValidationDraft item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
