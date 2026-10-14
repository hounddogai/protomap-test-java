package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public record NavManifestCodeLengthRule(int maxLength) implements NavManifestRule {
    @Override
    public List<String> check(NavManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
