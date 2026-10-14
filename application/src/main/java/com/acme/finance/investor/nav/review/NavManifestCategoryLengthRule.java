package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public record NavManifestCategoryLengthRule(int maxLength) implements NavManifestRule {
    @Override
    public List<String> check(NavManifest item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
