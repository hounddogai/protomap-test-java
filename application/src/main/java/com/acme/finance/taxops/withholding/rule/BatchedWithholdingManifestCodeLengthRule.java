package com.acme.finance.taxops.withholding.rule;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingManifestCodeLengthRule(int maxLength) implements BatchedWithholdingManifestRule {
    @Override
    public List<String> check(BatchedWithholdingManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
