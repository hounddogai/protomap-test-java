package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.List;

public record EliminationManifestRequiredLabelRule(String message) implements EliminationManifestRule {
    @Override
    public List<String> check(EliminationManifest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
