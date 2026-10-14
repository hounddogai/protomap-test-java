package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveWithholdingManifestCodeLengthRule(int maxLength) implements AdaptiveWithholdingManifestRule {
    @Override
    public List<String> check(AdaptiveWithholdingManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
