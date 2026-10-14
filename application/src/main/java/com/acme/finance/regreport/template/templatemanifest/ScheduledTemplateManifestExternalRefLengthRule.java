package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTemplateManifestExternalRefLengthRule(int maxLength) implements ScheduledTemplateManifestRule {
    @Override
    public List<String> check(ScheduledTemplateManifest item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
