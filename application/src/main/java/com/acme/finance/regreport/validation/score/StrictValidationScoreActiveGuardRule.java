package com.acme.finance.regreport.validation.score;

import java.util.ArrayList;
import java.util.List;

public record StrictValidationScoreActiveGuardRule(double limit) implements StrictValidationScoreRule {
    @Override
    public List<String> check(StrictValidationScore item) {
        if (item.isActive() && item.getScore() > limit) {
            return new ArrayList<>(List.of(String.format("score %s exceeds %s while active", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
