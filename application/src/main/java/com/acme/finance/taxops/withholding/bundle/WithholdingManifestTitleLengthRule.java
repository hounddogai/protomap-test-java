package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;

public record WithholdingManifestTitleLengthRule(int maxLength) implements WithholdingManifestRule {
    @Override
    public List<String> check(WithholdingManifest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
