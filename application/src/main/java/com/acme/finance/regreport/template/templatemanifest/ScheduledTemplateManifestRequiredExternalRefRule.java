package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTemplateManifestRequiredExternalRefRule(
        String message) implements ScheduledTemplateManifestRule {
    @Override
    public List<String> check(ScheduledTemplateManifest item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
