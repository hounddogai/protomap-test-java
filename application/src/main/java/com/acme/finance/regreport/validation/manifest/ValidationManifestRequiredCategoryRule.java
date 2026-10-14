package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public record ValidationManifestRequiredCategoryRule(String message) implements ValidationManifestRule {
    @Override
    public List<String> check(ValidationManifest item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
