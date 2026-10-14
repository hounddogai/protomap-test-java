package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.List;

public record EliminationManifestCodeLengthRule(int maxLength) implements EliminationManifestRule {
    @Override
    public List<String> check(EliminationManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
