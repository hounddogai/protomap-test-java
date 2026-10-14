package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackTemplateManifestLabelLengthRule(int maxLength) implements FallbackTemplateManifestRule {
    @Override
    public List<String> check(FallbackTemplateManifest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
