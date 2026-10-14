package com.acme.finance.regreport.template.item;

import java.util.ArrayList;
import java.util.List;

public record TemplateManifestRequiredTitleRule(String message) implements TemplateManifestRule {
    @Override
    public List<String> check(TemplateManifest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
