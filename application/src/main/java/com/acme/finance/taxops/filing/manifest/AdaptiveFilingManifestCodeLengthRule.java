package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveFilingManifestCodeLengthRule(int maxLength) implements AdaptiveFilingManifestRule {
    @Override
    public List<String> check(AdaptiveFilingManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
