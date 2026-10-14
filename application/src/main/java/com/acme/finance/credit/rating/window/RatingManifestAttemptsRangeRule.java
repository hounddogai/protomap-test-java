package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingManifestAttemptsRangeRule(int min, int max) implements RatingManifestRule {
    @Override
    public List<String> check(RatingManifest item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
