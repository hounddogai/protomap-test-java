package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackTemplateManifestRequiredCodeRule(String message) implements FallbackTemplateManifestRule {
    @Override
    public List<String> check(FallbackTemplateManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
