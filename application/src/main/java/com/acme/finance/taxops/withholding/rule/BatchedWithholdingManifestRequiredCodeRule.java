package com.acme.finance.taxops.withholding.rule;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingManifestRequiredCodeRule(String message) implements BatchedWithholdingManifestRule {
    @Override
    public List<String> check(BatchedWithholdingManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
