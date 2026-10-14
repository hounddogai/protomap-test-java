package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;

public record WithholdingManifestRequiredCodeRule(String message) implements WithholdingManifestRule {
    @Override
    public List<String> check(WithholdingManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
