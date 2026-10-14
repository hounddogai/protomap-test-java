package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTemplateManifestOwnerIdLengthRule(int maxLength) implements ScheduledTemplateManifestRule {
    @Override
    public List<String> check(ScheduledTemplateManifest item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
