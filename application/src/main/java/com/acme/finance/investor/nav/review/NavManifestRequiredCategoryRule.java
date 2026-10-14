package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public record NavManifestRequiredCategoryRule(String message) implements NavManifestRule {
    @Override
    public List<String> check(NavManifest item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
