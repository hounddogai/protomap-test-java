package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingManifestRevisionRangeRule(int min, int max) implements RatingManifestRule {
    @Override
    public List<String> check(RatingManifest item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
