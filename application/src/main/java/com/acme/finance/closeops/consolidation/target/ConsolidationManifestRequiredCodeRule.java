package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationManifestRequiredCodeRule(String message) implements ConsolidationManifestRule {
    @Override
    public List<String> check(ConsolidationManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
