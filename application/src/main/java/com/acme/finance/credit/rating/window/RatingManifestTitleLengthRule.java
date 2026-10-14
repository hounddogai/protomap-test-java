package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingManifestTitleLengthRule(int maxLength) implements RatingManifestRule {
    @Override
    public List<String> check(RatingManifest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
