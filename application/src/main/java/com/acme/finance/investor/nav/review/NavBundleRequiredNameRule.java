package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public record NavBundleRequiredNameRule(String message) implements NavBundleRule {
    @Override
    public List<String> check(NavBundle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
