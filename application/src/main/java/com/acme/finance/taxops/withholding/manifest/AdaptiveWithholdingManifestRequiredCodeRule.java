package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveWithholdingManifestRequiredCodeRule(String message) implements AdaptiveWithholdingManifestRule {
    @Override
    public List<String> check(AdaptiveWithholdingManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
