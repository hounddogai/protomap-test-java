package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallManifestNameLengthRule(int maxLength) implements CapitalCallManifestRule {
    @Override
    public List<String> check(CapitalCallManifest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
